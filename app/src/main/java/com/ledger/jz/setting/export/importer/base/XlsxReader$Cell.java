package com.ledger.jz.setting.export.importer.base;

import androidx.annotation.Keep;
import com.umeng.analytics.pro.bv;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes3.dex */
@Namespace(prefix = "x", reference = "http://schemas.openxmlformats.org/spreadsheetml/2006/main")
@Keep
@Root(name = bv.aD, strict = false)
public class XlsxReader$Cell {

    @Attribute(name = bv.az, required = false)
    public String style;

    @Attribute(name = bv.aG, required = false)
    public String type;

    @Element(name = bv.aC, required = false)
    public String value;
}
