package com.cxincx.jz.core.db;

import com.cxincx.jz.entity.AccountBookEntity;
import com.cxincx.jz.entity.AccountEntity;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.ItemTypeEntity;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.ShopEntity;
import com.cxincx.jz.entity.TagEntity;
import com.cxincx.jz.entity.TypeEntity;
import com.cxincx.jz.setting.backup.aliyun.AliyunpanFile;
import com.cxincx.jz.setting.backup.aliyun.AliyunpanFileList;
import io.objectbox.relation.ToMany;
import io.objectbox.relation.ToOne;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f319b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Serializable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f321f;

    public l(c4.b bVar, String str, String[] strArr, String str2, ArrayList arrayList) {
        this.f318a = 1;
        this.f321f = bVar;
        this.f319b = str;
        this.c = strArr;
        this.d = str2;
        this.f320e = arrayList;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: long[] */
    /* JADX WARN: Multi-variable type inference failed */
    public l(HashSet hashSet, AccountBookEntity accountBookEntity, long[] jArr, HashMap map, HashMap map2) {
        this.f318a = 0;
        this.f319b = hashSet;
        this.c = accountBookEntity;
        this.d = jArr;
        this.f320e = map;
        this.f321f = map2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap map;
        ItemTypeEntity itemTypeEntity;
        switch (this.f318a) {
            case 0:
                j8.a aVarN = h.n(DetailEntity.class);
                for (DetailEntity detailEntity : (HashSet<DetailEntity>) this.f319b) {
                    if (detailEntity != null) {
                        AccountEntity target = detailEntity.account.getTarget();
                        long[] jArr = (long[]) this.d;
                        AccountBookEntity accountBookEntity = (AccountBookEntity) this.c;
                        if (target != null && detailEntity.account.getTarget().books != null && !detailEntity.account.getTarget().books.contains(Long.valueOf(accountBookEntity.id))) {
                            jArr[1] = jArr[1] + 1;
                        } else if (detailEntity.account2.getTarget() == null || detailEntity.account2.getTarget().books == null || detailEntity.account2.getTarget().books.contains(Long.valueOf(accountBookEntity.id))) {
                            String str = detailEntity.itemType.getTarget().name;
                            String str2 = detailEntity.type.getTarget().name;
                            int i10 = detailEntity.detailType;
                            ItemTypeEntity itemTypeEntityU = q.u(str, i10, true, accountBookEntity.id, null);
                            if (itemTypeEntityU == null) {
                                String str3 = str2 + "-" + str + "-" + i10;
                                HashMap map2 = (HashMap) this.f320e;
                                if (map2.containsKey(str3)) {
                                    itemTypeEntityU = (ItemTypeEntity) map2.get(str3);
                                } else {
                                    ItemTypeEntity itemTypeEntity2 = new ItemTypeEntity(accountBookEntity.id, str, i10);
                                    TypeEntity typeEntityN = q.N(accountBookEntity.id, i10, str2, true);
                                    if (typeEntityN == null) {
                                        String str4 = str2 + "-" + i10;
                                        HashMap map3 = (HashMap) this.f321f;
                                        if (map3.containsKey(str4)) {
                                            typeEntityN = (TypeEntity) map3.get(str4);
                                            map = map2;
                                            itemTypeEntity = itemTypeEntity2;
                                        } else {
                                            map = map2;
                                            itemTypeEntity = itemTypeEntity2;
                                            TypeEntity typeEntity = new TypeEntity(accountBookEntity.id, str2, detailEntity.type.getTarget().icon, i10);
                                            map3.put(str4, typeEntity);
                                            typeEntityN = typeEntity;
                                        }
                                    } else {
                                        map = map2;
                                        itemTypeEntity = itemTypeEntity2;
                                    }
                                    itemTypeEntity.type.setTarget(typeEntityN);
                                    typeEntityN.items.add(itemTypeEntity);
                                    map.put(str3, itemTypeEntity);
                                    itemTypeEntityU = itemTypeEntity;
                                }
                            }
                            if (itemTypeEntityU != null) {
                                detailEntity.itemType.setTarget(itemTypeEntityU);
                                detailEntity.type.setTarget(itemTypeEntityU.type.getTarget());
                                detailEntity.typeName = itemTypeEntityU.type.getTarget().name;
                                ToMany<TagEntity> toMany = detailEntity.tags;
                                if (toMany != null && toMany.size() > 0) {
                                    ArrayList arrayList = new ArrayList(detailEntity.tags.size());
                                    Iterator<TagEntity> it = detailEntity.tags.iterator();
                                    while (it.hasNext()) {
                                        TagEntity tagEntityH = q.J(accountBookEntity.id, 0L, it.next().name);
                                        if (tagEntityH != null) {
                                            arrayList.add(tagEntityH);
                                        }
                                    }
                                    detailEntity.tags.clear();
                                    detailEntity.tags.addAll(arrayList);
                                }
                                ToOne<ShopEntity> toOne = detailEntity.shop;
                                if (toOne != null && toOne.getTarget() != null) {
                                    ShopEntity shopEntityD = q.D(accountBookEntity.id, detailEntity.shop.getTarget().name);
                                    if (shopEntityD != null) {
                                        detailEntity.shop.setTarget(shopEntityD);
                                    }
                                }
                                ToMany<MemberEntity> toMany2 = detailEntity.members;
                                if (toMany2 != null && toMany2.size() > 0) {
                                    ArrayList arrayList2 = new ArrayList(detailEntity.members.size());
                                    Iterator<MemberEntity> it2 = detailEntity.members.iterator();
                                    while (it2.hasNext()) {
                                        MemberEntity memberEntityW = q.w(accountBookEntity.id, it2.next().name);
                                        if (memberEntityW != null) {
                                            arrayList2.add(memberEntityW);
                                        }
                                    }
                                    detailEntity.members.clear();
                                    detailEntity.members.addAll(arrayList2);
                                }
                                detailEntity.accountBook.setTarget(accountBookEntity);
                                aVarN.j(detailEntity);
                                jArr[0] = jArr[0] + 1;
                                List<DetailEntity> listA = q.A(detailEntity.id, false);
                                if (k0.a.C(listA)) {
                                    for (DetailEntity detailEntity2 : listA) {
                                        detailEntity2.accountBook.setTarget(accountBookEntity);
                                        detailEntity2.itemType.setTarget(h.t(detailEntity.accountBook.getTarget().id, "退款"));
                                        detailEntity2.type.setTarget(h.u(detailEntity.accountBook.getTarget().id));
                                        aVarN.j(detailEntity2);
                                    }
                                }
                            }
                        } else {
                            jArr[1] = jArr[1] + 1;
                        }
                    }
                }
                break;
            default:
                String[] strArr = (String[]) this.c;
                w.t("AliyunpanHelper", "getFileList");
                com.alicloud.databox.opensdk.k kVarD;
                try {
                    kVarD = ((com.alicloud.databox.opensdk.e) ((c4.b) this.f321f).f333b).d(new w0.d((String) this.f319b, strArr[0], (String) this.d, 5));
                } catch (Exception e2) {
                    e2.printStackTrace();
                    kVarD = null;
                }
                if (kVarD != null) {
                    AliyunpanFileList aliyunpanFileList = (AliyunpanFileList) com.cxincx.jz.utils.a.b(AliyunpanFileList.class, kVarD.f548b.c());
                    if (aliyunpanFileList != null) {
                        List<AliyunpanFile> list = aliyunpanFileList.items;
                        if (list != null) {
                            ((ArrayList) this.f320e).addAll(list);
                        }
                        strArr[0] = aliyunpanFileList.next_marker;
                    } else {
                        strArr[0] = null;
                    }
                } else {
                    strArr[0] = null;
                }
                break;
        }
    }
}
