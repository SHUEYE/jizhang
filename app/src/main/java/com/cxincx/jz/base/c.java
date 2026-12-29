package com.cxincx.jz.base;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.RequestManagerTreeNode;
import com.bumptech.glide.request.RequestOptions;

public final class c extends RequestManager {
    public c(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode treeNode, Context context) {
        super(glide, lifecycle, treeNode, context);
    }

    public <ResourceType> RequestBuilder<ResourceType> k(Class<ResourceType> cls) {
        return as(cls);
    }

    public RequestBuilder<Drawable> m() {
        return asDrawable();
    }

    public RequestBuilder<Drawable> q(Integer num) {
        return load(num);
    }

    public RequestBuilder<Drawable> r(String str) {
        return load(str);
    }

    public void u(RequestOptions opts) {
        setRequestOptions(opts);
    }
}
