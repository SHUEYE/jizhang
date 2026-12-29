package com.cxincx.jz.ui;

import com.cxincx.jz.entity.*;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.*;
import java.text.SimpleDateFormat;

/** Read-only report snapshot. Uses the same inclusion and book predicates as ChartViewModel. */
public final class StatisticsData {
    public static final class Row {
        public long id,time,accountId,bookId; public int type; public double amount;
        public String category,item,account,shop,remark,book;
        public final Map<String,Double> tags=new LinkedHashMap<>(),members=new LinkedHashMap<>();
        public String name(){return remark==null||remark.trim().isEmpty()?item:remark;}
    }
    public static final class Group {
        public String name; public double amount; public final List<Row> rows=new ArrayList<>();
        Group(String n){name=n;}
    }
    public long start,end,previousStart,previousEnd; public final long[] monthStarts=new long[6],monthEnds=new long[6]; public int elapsed,days;
    public double expense,income,priorExpense,priorIncome,budget;
    public String symbol="¥"; public final List<Row> rows=new ArrayList<>(),prior=new ArrayList<>(),history=new ArrayList<>();
    public final Set<String> accountNames=new LinkedHashSet<>();
    public boolean hideTags,hideShops;
    public static String date(long time,String format){return new SimpleDateFormat(format,Locale.CHINA).format(new Date(time));}
    public static long midnight(long t){Calendar c=Calendar.getInstance();c.setTimeInMillis(t);c.set(11,0);c.set(12,0);c.set(13,0);c.set(14,0);return c.getTimeInMillis();}
    public static long shift(long t,int field,int delta){Calendar c=Calendar.getInstance();c.setTimeInMillis(t);c.add(field,delta);return c.getTimeInMillis();}
    public static int dayCount(long a,long b){if(b<a)return 0;Calendar c=Calendar.getInstance();c.setTimeInMillis(midnight(a));int n=0;while(c.getTimeInMillis()<=b){n++;c.add(Calendar.DATE,1);}return n;}
    public static String change(double now,double before){return Math.abs(before)<.000001?"—":String.format(Locale.CHINA,"%+.1f%%",(now-before)/Math.abs(before)*100);}
    private static boolean selected(long id,long[] books){for(long b:books)if(b==-1||b==id||(b<=1&&id<=1))return true;return false;}
    private static String or(String a,String b){return a==null||a.isEmpty()?b:a;}
    private static List<DetailEntity> query(long start,long end,long[] books,int type){
        QueryBuilder<DetailEntity> b=com.cxincx.jz.core.db.h.n(DetailEntity.class).l();
        b.equal(DetailEntity_.isDelete,false);
        com.cxincx.jz.account.vm.e.d(b,DetailEntity_.isPre,false,DetailEntity_.isPre);
        b.between(DetailEntity_.time,new Date(start),new Date(end));b.equal(DetailEntity_.detailType,type);
        b.isNull(DetailEntity_.isNotInclude);b.or();b.equal(DetailEntity_.isNotInclude,false);
        b.isNull(DetailEntity_.bx);b.or();b.equal(DetailEntity_.bx,0L);
        h3.b.a(b,books);Query<DetailEntity> q=b.build();try{return q.find();}finally{q.close();}
    }
    private static Row copy(DetailEntity d){
        Row r=new Row();r.id=d.id;r.time=d.time.getTime();r.type=d.detailType;r.amount=d.amount-d.refundAmount;r.remark=d.remark;
        TypeEntity type=d.type.getTarget();ItemTypeEntity item=d.itemType.getTarget();AccountEntity account=d.account.getTarget();ShopEntity shop=d.shop.getTarget();
        r.category=or(d.typeName,type==null?"未分类":type.name);r.item=or(d.itemTypeName,item==null?r.category:item.name);
        r.bookId=d.accountBook.getTargetId();AccountBookEntity book=d.accountBook.getTarget();r.book=book==null?"默认账本":book.name;
        r.accountId=d.account.getTargetId();r.account=account==null?"无账户":account.name;r.shop=shop==null?"无商家":shop.name;
        for(TagEntity t:d.tags)r.tags.put(t.name,r.amount);if(r.tags.isEmpty())r.tags.put("无标签",r.amount);
        if(d.members.isEmpty())r.members.put("无成员",r.amount);
        else if(d.memberAmount!=null&&d.memberAmount.data!=null){for(MemberEntity m:d.members){double amount=0;for(MemberAmountEntity$Item a:d.memberAmount.data)if(a.memberId==m.id)amount=com.cxincx.jz.setting.currency.c.a(a.amount,d.currency);r.members.put(m.name,amount);}}
        else {double part=Math.round(r.amount/d.members.size()*100)/100d;for(int i=0;i<d.members.size();i++)r.members.put(d.members.get(i).name,i==0?r.amount-part*(d.members.size()-1):part);}
        return r;
    }
    public static StatisticsData load(long start,long end,long[] books,boolean year,boolean custom){
        StatisticsData s=new StatisticsData();s.start=start;s.end=end;s.days=dayCount(start,end);s.elapsed=dayCount(start,Math.min(end,System.currentTimeMillis()));
        int field=year?Calendar.YEAR:Calendar.MONTH;
        if(custom){s.previousStart=shift(start,Calendar.DATE,-s.days);s.previousEnd=shift(end,Calendar.DATE,-s.days);}
        else{s.previousStart=shift(start,field,-1);s.previousEnd=shift(end,field,-1);}
        // Compare the same elapsed portion, rather than a partial current month to a whole previous month.
        long cutoff=Math.min(end,System.currentTimeMillis());long priorCutoff=cutoff<start?s.previousStart-1:(custom?shift(cutoff,Calendar.DATE,-s.days):shift(cutoff,field,-1));
        for(int i=0;i<6;i++){Calendar month=Calendar.getInstance();month.setTimeInMillis(end);month.add(Calendar.MONTH,i-5);s.monthStarts[i]=com.cxincx.jz.core.util.d.o((Calendar)month.clone(),false).getTime();s.monthEnds[i]=com.cxincx.jz.core.util.d.l((Calendar)month.clone(),false).getTime();}
        long from=Math.min(s.monthStarts[0],Math.min(start,s.previousStart));long queryEnd=Math.max(end,s.monthEnds[5]);
        for(int type=0;type<=1;type++)for(DetailEntity d:query(from,queryEnd,books,type)){
            Row r=copy(d);s.history.add(r);
            if(r.time>=start&&r.time<=end){s.rows.add(r);if(type==0)s.expense+=r.amount;else s.income+=r.amount;}
            if(r.time>=s.previousStart&&r.time<=Math.min(s.previousEnd,priorCutoff)){s.prior.add(r);if(type==0)s.priorExpense+=r.amount;else s.priorIncome+=r.amount;}
        }
        Collections.sort(s.rows,(a,b)->Long.compare(b.time,a.time));
        s.hideTags=AppConfigEntity.a("hide_tag_none",false);s.hideShops=AppConfigEntity.a("hide_shop_none",false);
        for(AccountEntity a:(List<AccountEntity>)com.cxincx.jz.core.db.h.n(AccountEntity.class).g()){
            boolean book=selected(a.bookId,books);if(a.books!=null)for(long id:a.books)book|=selected(id,books);
            if(!a.isDelete&&!a.isHide&&book)s.accountNames.add(a.name);
        }
        for(Row r:s.rows)s.accountNames.add(r.account);
        if(books.length==1&&books[0]!=-1&&!custom){
            for(BudgetItemEntity b:(List<BudgetItemEntity>)com.cxincx.jz.core.db.h.n(BudgetItemEntity.class).g())if(selected(b.bookId,books)&&b.isDefault&&!b.isHide&&b.detailType==0&&b.type==(year?1:0)){
                boolean exact=b.startDate!=null&&b.endDate!=null&&Math.abs(midnight(b.startDate.getTime())-midnight(start))<1000&&Math.abs(midnight(b.endDate.getTime())-midnight(end))<1000;
                Calendar today=Calendar.getInstance();long currentStart=(year?com.cxincx.jz.core.util.d.w((Calendar)today.clone(),false):com.cxincx.jz.core.util.d.o((Calendar)today.clone(),false)).getTime(),currentEnd=(year?com.cxincx.jz.core.util.d.u((Calendar)today.clone(),false):com.cxincx.jz.core.util.d.l((Calendar)today.clone(),false)).getTime();boolean currentPeriod=midnight(start)==midnight(currentStart)&&midnight(end)==midnight(currentEnd);if(exact||b.isRepeat&&currentPeriod)s.budget=b.d();
            }
            if(!year&&s.budget<=0)for(BudgetEntity b:(List<BudgetEntity>)com.cxincx.jz.core.db.h.n(BudgetEntity.class).g())if(selected(b.bookId,books)&&b.type==0&&date(start,"yyyy-MM").equals(b.date))s.budget=b.limit;
        }
        try{CurrencyEntity currency=com.cxincx.jz.setting.currency.c.d(com.cxincx.jz.core.state.d.s().a().currency);if(currency!=null&&currency.code!=null){s.symbol=currency.code+" ";try{s.symbol=java.util.Currency.getInstance(currency.code).getSymbol(Locale.CHINA);}catch(IllegalArgumentException customCurrency){/* Preserve custom currency code. */}}}catch(Exception ignored){}
        return s;
    }
    public List<Row> typed(int type){List<Row> out=new ArrayList<>();for(Row r:rows)if(r.type==type)out.add(r);return out;}
    public static double sum(List<Row> rows){double n=0;for(Row r:rows)n+=r.amount;return n;}
    public List<Group> groups(List<Row> source,int dimension,int type){
        Map<String,Group> map=new LinkedHashMap<>();
        for(Row r:source)if(r.type==type){Map<String,Double> facets=new LinkedHashMap<>();
            if(dimension==2)facets.putAll(r.tags);else if(dimension==3)facets.putAll(r.members);
            else facets.put(dimension==0?r.category:dimension==1?r.item:dimension==4?r.shop:r.account,r.amount);
            for(Map.Entry<String,Double> f:facets.entrySet()){
                if(dimension==2&&hideTags&&"无标签".equals(f.getKey())||dimension==4&&hideShops&&"无商家".equals(f.getKey()))continue;
                Group g=map.get(f.getKey());if(g==null){g=new Group(f.getKey());map.put(g.name,g);}g.amount+=f.getValue();g.rows.add(r);
            }
        }
        List<Group> out=new ArrayList<>(map.values());Collections.sort(out,(a,b)->Double.compare(b.amount,a.amount));return out;
    }
    public List<Row> between(long a,long b){List<Row> out=new ArrayList<>();for(Row r:rows)if(r.time>=a&&r.time<=b)out.add(r);return out;}
}
