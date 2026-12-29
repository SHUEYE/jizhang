package com.ledger.jz.detail.selector.vm;

import com.ledger.jz.setting.base.BaseManageViewModel;
import com.ledger.jz.setting.base.h;
import com.ledger.jz.setting.base.i;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseSelectViewModel<GroupModel extends i, ChildModel extends h> extends BaseManageViewModel<GroupModel, ChildModel> {
    public static final int STYLE_ALL = 0;
    public static final int STYLE_GROUP = 1;
    public boolean mStyle;
}
