package h5;

import com.cxincx.jz.core.db.h;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.DetailEntity_;
import com.cxincx.jz.setting.type.vm.TypeEditViewModel;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f6337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6338b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TypeEditViewModel d;

    public a(TypeEditViewModel typeEditViewModel, boolean z4, String str, boolean z7) {
        this.d = typeEditViewModel;
        this.f6337a = z4;
        this.f6338b = str;
        this.c = z7;
    }
    public final void run() {
        j8.a aVarN = h.n(DetailEntity.class);
        QueryBuilder queryBuilderL = aVarN.l();
        Property<DetailEntity> property = DetailEntity_.itemTypeId;
        TypeEditViewModel typeEditViewModel = this.d;
        queryBuilderL.equal(property, typeEditViewModel.mItemTypeEntity.id);
        Query queryD = queryBuilderL.build();
        List<DetailEntity> listR = queryD.find();
        queryD.close();
        if (k0.a.C(listR)) {
            for (DetailEntity detailEntity : listR) {
                if (this.f6337a) {
                    detailEntity.itemTypeName = this.f6338b;
                }
                if (this.c) {
                    detailEntity.type.setTarget(typeEditViewModel.mTypeEntity);
                    detailEntity.typeName = typeEditViewModel.mTypeEntity.name;
                }
            }
        }
        aVarN.k(listR);
    }
}
