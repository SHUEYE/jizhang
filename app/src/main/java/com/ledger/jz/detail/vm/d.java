package com.ledger.jz.detail.vm;

import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.TemplateEntity;
import com.ledger.jz.entity.TemplateEntity_;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1585b;

    public /* synthetic */ d(int i10, Object obj) {
        this.f1584a = i10;
        this.f1585b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.ledger.jz.detail.vm.DetailTemplateViewModel.a(com.ledger.jz.detail.vm.DetailTemplateViewModel):long */
    public final void run() {
        switch (this.f1584a) {
            case 0:
                DetailCreateFragmentViewModel detailCreateFragmentViewModel = (DetailCreateFragmentViewModel) this.f1585b;
                detailCreateFragmentViewModel.loadTypeData();
                detailCreateFragmentViewModel.loadAccount();
                break;
            case 1:
                for (Object _o : ((j) this.f1585b).f1600a) {
                    DetailPhotoAutoDeleter$Item detailPhotoAutoDeleter$Item = (DetailPhotoAutoDeleter$Item) _o;
                    com.ledger.jz.core.state.l.e(detailPhotoAutoDeleter$Item.f1541a);
                    j7.c.a("DetailPhotoAutoDeleter delete : " + detailPhotoAutoDeleter$Item.f1541a);
                }
                break;
            default:
                QueryBuilder queryBuilderL = com.ledger.jz.core.db.h.n(TemplateEntity.class).l();
                queryBuilderL.equal(TemplateEntity_.bookId, ((DetailTemplateViewModel) this.f1585b).mBookId);
                queryBuilderL.order(TemplateEntity_.order, 0);
                Query queryD = queryBuilderL.build();
                List listR = queryD.find();
                int size = listR.size();
                for (int i10 = 0; i10 < size; i10++) {
                    TemplateEntity templateEntity = (TemplateEntity) listR.get(i10);
                    if (DetailEntity.w(templateEntity.detailType)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(DetailEntity.i(templateEntity.detailType));
                        sb.append(" - ");
                        sb.append(templateEntity.itemType.getTarget() == null ? "" : templateEntity.itemType.getTarget().name);
                        sb.append(" - ");
                        sb.append(templateEntity.account.getTarget() != null ? templateEntity.account.getTarget().name : "");
                        templateEntity.info = sb.toString();
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(DetailEntity.i(templateEntity.detailType));
                        sb2.append(" - ");
                        sb2.append(templateEntity.itemType.getTarget() == null ? "" : templateEntity.itemType.getTarget().name);
                        sb2.append(" - ");
                        sb2.append(templateEntity.account.getTarget() == null ? "" : templateEntity.account.getTarget().name);
                        sb2.append("转");
                        sb2.append(templateEntity.account2.getTarget() != null ? templateEntity.account2.getTarget().name : "");
                        templateEntity.info = sb2.toString();
                    }
                    if (templateEntity.currencyAmount > 0.0d) {
                        templateEntity.info += " - " + com.ledger.jz.utils.b.b(templateEntity.currencyAmount, templateEntity.currency);
                    }
                    if (i10 >= 2 && !o1.a.f7875i) {
                        templateEntity.needVip = true;
                    }
                }
                ((DetailTemplateViewModel) this.f1585b).mLiveData.postValue(listR);
                queryD.close();
                break;
        }
    }
}
