package o3;

import com.cxincx.jz.detail.search.vm.SearchViewModel;
import com.cxincx.jz.entity.DetailEntity;
import com.cxincx.jz.entity.MemberEntity;
import com.cxincx.jz.entity.TagEntity;
import io.objectbox.query.QueryFilter;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements QueryFilter<DetailEntity> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SearchViewModel f7894a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.cxincx.jz.detail.search.vm.SearchViewModel.loadData():void] */
    public /* synthetic */ c(SearchViewModel searchViewModel) {
        this.f7894a = searchViewModel;
    }
    @Override
    public boolean keep(DetailEntity obj) {
        return b(obj);
    }
    public boolean b(Object obj) {
        boolean z4;
        boolean zB;
        DetailEntity detailEntity = (DetailEntity) obj;
        SearchViewModel searchViewModel = this.f7894a;
        if (searchViewModel.mFilterModel.f1462k != null && k0.a.C(detailEntity.members)) {
            Iterator<MemberEntity> it = detailEntity.members.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z4 = false;
                    break;
                }
                if (k0.a.A(searchViewModel.mFilterModel.f1462k, it.next().id)) {
                    z4 = true;
                    break;
                }
            }
        } else {
            z4 = false;
        }
        if (searchViewModel.mFilterModel.f1461j != null) {
            zB = k0.a.A(searchViewModel.mFilterModel.f1461j, 0L) ? k0.a.B(detailEntity.tags) : false;
            if (!zB) {
                Iterator<TagEntity> it2 = detailEntity.tags.iterator();
                while (it2.hasNext()) {
                    if (k0.a.A(searchViewModel.mFilterModel.f1461j, it2.next().id)) {
                        zB = true;
                        break;
                    }
                }
            }
        } else {
            zB = false;
        }
        return searchViewModel.mFilterModel.f1462k == null || searchViewModel.mFilterModel.f1461j == null ? z4 || zB : z4 && zB;
    }
}
