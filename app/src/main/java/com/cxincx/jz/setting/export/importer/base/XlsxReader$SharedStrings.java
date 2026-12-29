package com.cxincx.jz.setting.export.importer.base;

import androidx.annotation.Keep;
import java.util.List;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes3.dex */
@Namespace(prefix = "x", reference = "http://schemas.openxmlformats.org/spreadsheetml/2006/main")
@Keep
@Root(name = "sst", strict = false)
public class XlsxReader$SharedStrings {

    @ElementList(entry = "si", inline = true, required = false)
    public List<XlsxReader$StringItem> items;
}
