package com.cxincx.jz.setting.export.importer.base;

import androidx.annotation.Keep;
import java.util.List;
import org.simpleframework.xml.ElementList;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class XlsxReader$CellXfs {

    @ElementList(entry = "xf", inline = true, required = false)
    public List<XlsxReader$Xf> xfList;
}
