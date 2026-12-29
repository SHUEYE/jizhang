package com.ledger.jz.setting.export.importer.base;

import androidx.annotation.Keep;
import java.util.List;
import org.simpleframework.xml.ElementList;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class XlsxReader$NumFmts {

    @ElementList(entry = "numFmt", inline = true, required = false)
    public List<XlsxReader$NumFmt> numFmtList;
}
