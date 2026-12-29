package com.cxincx.jz.setting.export.importer.base;

import androidx.annotation.Keep;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes3.dex */
@Namespace(prefix = "x", reference = "http://schemas.openxmlformats.org/spreadsheetml/2006/main")
@Keep
@Root(name = "workbook", strict = false)
public class XlsxReader$Workbook {

    @Element(name = "sheets", required = false)
    public XlsxReader$Sheets sheets;
}
