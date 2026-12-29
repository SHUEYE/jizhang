package o3;

import com.cxincx.jz.core.db.h;
import com.cxincx.jz.detail.search.vm.SearchViewModel;
import com.cxincx.jz.entity.SearchHistoryEntity;
import com.cxincx.jz.entity.SearchHistoryEntity_;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchViewModel f7897b;

    public e(SearchViewModel searchViewModel, String str) {
        this.f7897b = searchViewModel;
        this.f7896a = str;
    }
    public final void run() {
        QueryBuilder queryBuilderL = h.n(SearchHistoryEntity.class).l();
        queryBuilderL.equal(SearchHistoryEntity_.bookId, com.cxincx.jz.core.state.d.s().a().id);
        Property<SearchHistoryEntity> property = SearchHistoryEntity_.text;
        QueryBuilder.StringOrder stringOrder = QueryBuilder.StringOrder.CASE_SENSITIVE;
        String str = this.f7896a;
        queryBuilderL.equal(property, str, stringOrder);
        Query queryD = queryBuilderL.build();
        SearchHistoryEntity searchHistoryEntity = (SearchHistoryEntity) queryD.findFirst();
        queryD.close();
        if (searchHistoryEntity == null) {
            searchHistoryEntity = new SearchHistoryEntity(str);
        } else {
            searchHistoryEntity.order = System.currentTimeMillis();
        }
        h.n(SearchHistoryEntity.class).j(searchHistoryEntity);
        this.f7897b.loadHistory();
    }
}
