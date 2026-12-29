package com.cxincx.jz.detail.selector.vm;

import com.cxincx.jz.setting.base.BaseManageViewModel;
import com.cxincx.jz.setting.base.h;
import com.cxincx.jz.setting.base.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseSelectViewModel<GroupModel extends i, ChildModel extends h> extends BaseManageViewModel<GroupModel, ChildModel> {
    public static final int STYLE_ALL = 0;
    public static final int STYLE_GROUP = 1;
    public boolean mStyle;
}
