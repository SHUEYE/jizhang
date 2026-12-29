package com.ledger.jz.setting.export.importer.base;

import androidx.annotation.Keep;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Namespace;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes3.dex */
@Namespace(prefix = "x", reference = "http://schemas.openxmlformats.org/spreadsheetml/2006/main")
@Keep
@Root(name = "styleSheet", strict = false)
public class XlsxReader$Styles {

    @Element(name = "cellXfs", required = false)
    public XlsxReader$CellXfs cellXfs;

    @Element(name = "numFmts", required = false)
    public XlsxReader$NumFmts numFmts;
}
