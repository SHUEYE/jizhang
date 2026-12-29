package n8;

import com.cxincx.jz.detail.base.BaseDetailListViewModel;
import com.cxincx.jz.detail.search.vm.SearchViewModel;
import java.util.ArrayDeque;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements a, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f7787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l5.a f7788b;
    public final /* synthetic */ g c;

    public f(g gVar, d dVar) {
        this.c = gVar;
        this.f7787a = dVar;
        if (gVar.g != null) {
            this.f7788b = new l5.a(4, this);
        }
    }
    public final a a() {
        return this.c.c;
    }
    public final void b(Object obj) {
        if (this.c.f7792f == null) {
            c(obj);
            return;
        }
        if (this.f7787a.f7785a) {
            return;
        }
        try {
            o3.c cVar = this.c.f7792f;
            cVar.getClass();
            List list = (List) obj;
            SearchViewModel searchViewModel = cVar.f7894a;
            ((BaseDetailListViewModel) searchViewModel).mDetailList = list;
            c(searchViewModel.transformData(list));
        } catch (Throwable th) {
            RuntimeException runtimeException = new RuntimeException("Transformer failed without an ErrorObserver set", th);
            runtimeException.printStackTrace();
            throw runtimeException;
        }
    }

    public final void c(Object obj) {
        k8.a aVar;
        if (this.f7787a.f7785a) {
            return;
        }
        g gVar = this.c;
        k8.b bVar = gVar.g;
        if (bVar == null) {
            try {
                gVar.c.b(obj);
                return;
            } catch (Error | RuntimeException e2) {
                RuntimeException runtimeException = new RuntimeException("Observer failed without an ErrorObserver set", e2);
                runtimeException.printStackTrace();
                throw runtimeException;
            }
        }
        l5.a aVar2 = this.f7788b;
        synchronized (((ArrayDeque) bVar.f7198b)) {
            aVar = (k8.a) ((ArrayDeque) bVar.f7198b).poll();
        }
        if (aVar == null) {
            aVar = new k8.a(bVar);
        }
        aVar.f7195a = aVar2;
        aVar.f7196b = obj;
        bVar.post(aVar);
    }
}
