package com.cxincx.jz.setting.export.importer.base;

import androidx.annotation.Keep;
import org.simpleframework.xml.Attribute;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes3.dex */
@Namespace(prefix = "x", reference = "http://schemas.openxmlformats.org/spreadsheetml/2006/main")
@Keep
@Root(name = "sheet", strict = false)
public class XlsxReader$Sheet {

    @Attribute(name = "id", required = false)
    public String id;

    @Attribute(name = "name")
    public String name;

    @Attribute(name = "sheetId")
    public String sheetId;
}
