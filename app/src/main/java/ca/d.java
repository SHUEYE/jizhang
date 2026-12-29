package ca;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Map {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.SetType f367b;

    public d(HashMap map, c.SetType multimapSet$SetType) {
        this.f366a = map;
        this.f367b = multimapSet$SetType;
    }

    public final AbstractSet a() {
        int[] iArr = c.f365a;
        c.SetType multimapSet$SetType = this.f367b;
        int i10 = iArr[multimapSet$SetType.ordinal()];
        if (i10 == 1) {
            return new HashSet();
        }
        if (i10 == 2) {
            return new CopyOnWriteArraySet();
        }
        throw new IllegalStateException("Unknown set type: " + multimapSet$SetType);
    }

    /* JADX DEBUG: Method merged with bridge method: get(Ljava/lang/Object;)Ljava/lang/Object; */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final synchronized Collection get(Object obj) {
        return (Collection) this.f366a.get(obj);
    }

    public final synchronized void c(Integer num, n8.a aVar) {
        try {
            Collection collectionA = (Collection) this.f366a.get(num);
            if (collectionA == null) {
                collectionA = a();
                this.f366a.put(num, collectionA);
            }
            collectionA.add(aVar);
            collectionA.size();
        } catch (Throwable th) {
            throw th;
        }
    }
    public final synchronized void clear() {
        this.f366a.clear();
    }
    public final synchronized boolean containsKey(Object obj) {
        return this.f366a.containsKey(obj);
    }
    public final synchronized boolean containsValue(Object obj) {
        return this.f366a.containsValue(obj);
    }
    public final synchronized Set entrySet() {
        return this.f366a.entrySet();
    }
    public final synchronized boolean equals(Object obj) {
        return this.f366a.equals(obj);
    }
    public final synchronized int hashCode() {
        return this.f366a.hashCode();
    }
    public final synchronized boolean isEmpty() {
        return this.f366a.isEmpty();
    }
    public final synchronized Set keySet() {
        return this.f366a.keySet();
    }
    public final Object put(Object obj, Object obj2) {
        Collection collection;
        Collection collection2 = (Collection) obj2;
        synchronized (this) {
            collection = (Collection) this.f366a.put(obj, collection2);
        }
        return collection;
    }
    public final void putAll(Map map) {
        this.f366a.putAll(map);
    }
    public final Object remove(Object obj) {
        Collection collection;
        synchronized (this) {
            collection = (Collection) this.f366a.remove(obj);
        }
        return collection;
    }
    public final synchronized int size() {
        return this.f366a.size();
    }
    public final synchronized Collection values() {
        return this.f366a.values();
    }
}
