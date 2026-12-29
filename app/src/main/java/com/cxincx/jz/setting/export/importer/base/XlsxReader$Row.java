package com.cxincx.jz.setting.export.importer.base;

import androidx.annotation.Keep;
import com.umeng.analytics.pro.bv;
import java.util.List;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes3.dex */
@Namespace(prefix = "x", reference = "http://schemas.openxmlformats.org/spreadsheetml/2006/main")
@Keep
@Root(name = "row", strict = false)
public class XlsxReader$Row {

    @ElementList(entry = bv.aD, inline = true, required = false)
    public List<XlsxReader$Cell> cells;
}
