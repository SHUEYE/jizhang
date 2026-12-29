package com.cxincx.jz.detail.base;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.FileProvider;
import com.cxincx.base.activity.BaseApplication;
import com.cxincx.jz.base.XXBaseActivity;
import com.cxincx.jz.setting.auto.s;
import com.cxincx.jz.setting.export.ImportAccountActivity;
import com.cxincx.jz.setting.export.ImportFragment;
import com.cxincx.jz.setting.export.importer.base.XlsxReader$Cell;
import com.cxincx.jz.setting.export.importer.base.XlsxReader$Row;
import com.cxincx.jz.setting.export.importer.base.XlsxReader$Sheet;
import com.cxincx.jz.setting.export.importer.base.XlsxReader$SheetData;
import com.cxincx.jz.setting.export.importer.base.XlsxReader$Sheets;
import com.cxincx.jz.setting.export.importer.base.XlsxReader$Workbook;
import com.cxincx.jz.setting.export.importer.base.XlsxReader$Worksheet;
import com.cxincx.jz.setting.export.vm.ImportViewModel;
import com.hjq.toast.Toaster;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipFile;
import kotlin.reflect.w;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends com.cxincx.jz.core.db.a {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ XXBaseActivity f1320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Serializable f1321f;
    public final /* synthetic */ Object g;

    public d(XXBaseActivity xXBaseActivity, String str, String str2) {
        this.d = 2;
        this.f1321f = str;
        this.f1320e = xXBaseActivity;
        this.g = str2;
    }

    public /* synthetic */ d(Object obj, Serializable serializable, XXBaseActivity xXBaseActivity, int i10) {
        this.d = i10;
        this.g = obj;
        this.f1321f = serializable;
        this.f1320e = xXBaseActivity;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:244:0x00f8 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:250:0x01bb */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:251:0x00bb */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:287:0x023b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:297:0x0289 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:298:0x0289 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:303:0x02c9 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:304:0x02c9 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:61:0x0154 */
    /* JADX DEBUG: Type inference failed for r2v1. Raw type applied. Possible types: ViewModel */
    /* JADX DEBUG: Type inference failed for r3v0. Raw type applied. Possible types: ViewModel */
    /* JADX WARN: Code duplicated, block: B:100:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:102:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:105:0x01f6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:108:0x0206  */
    /* JADX WARN: Code duplicated, block: B:113:0x0220 A[LOOP:6: B:111:0x021a->B:113:0x0220, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:215:0x0400  */
    /* JADX WARN: Code duplicated, block: B:218:0x040e  */
    /* JADX WARN: Code duplicated, block: B:222:0x042b  */
    /* JADX WARN: Code duplicated, block: B:225:0x043a  */
    /* JADX WARN: Code duplicated, block: B:227:0x0442  */
    /* JADX WARN: Code duplicated, block: B:237:0x0463  */
    /* JADX WARN: Code duplicated, block: B:238:0x0465  */
    /* JADX WARN: Code duplicated, block: B:256:0x0241 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x041a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:? A[LOOP:2: B:216:0x0408->B:277:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x0453 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d3  */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x01d3, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v11 */
    /* JADX WARN: Type inference failed for: r21v12 */
    /* JADX WARN: Type inference failed for: r21v13 */
    /* JADX WARN: Type inference failed for: r21v14 */
    /* JADX WARN: Type inference failed for: r21v15 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    // Verified restoration copied from java-methods/com/cxincx/jz/detail/base/d.java; raw DEX member names.
    // Restoration source copied from java-methods/com/cxincx/jz/detail/base/d.java; raw DEX member names. See current build validation report.
    public final Object d(Object... arguments) {
    Void[] ignored = (Void[]) arguments;
    if (this.d == 0) {
        com.cxincx.jz.core.db.h.I(new com.cxincx.jz.detail.base.c(0, this));
        return null;
    }
    if (this.d != 1) {
        try {
            java.io.File source = new java.io.File((String) this.f1321f);
            String exportPath = com.cxincx.base.activity.BaseApplication.f1092a.getCacheDir().getAbsolutePath()
                    + java.io.File.separator + "export" + java.io.File.separator;
            java.io.File directory = new java.io.File(exportPath);
            if (!directory.exists()) {
                directory.mkdir();
            }
            java.io.File copy = new java.io.File(directory, source.getName());
            t2.a.b(source, copy, true);
            return copy.getAbsolutePath();
        } catch (Exception error) {
            if (!(error instanceof java.io.IOException)) {
                throw new RuntimeException(error);
            }
            error.printStackTrace();
            return null;
        }
    }

    com.cxincx.jz.setting.export.ImportFragment fragment =
            (com.cxincx.jz.setting.export.ImportFragment) this.g;
    int type = ((com.cxincx.jz.setting.export.vm.ImportViewModel) fragment.getViewModel()).getType();
    long bookId = ((com.cxincx.jz.setting.export.vm.ImportViewModel) fragment.getViewModel())
            .getAccountBookEntity().id;
    boolean onlyIncomeExpense = fragment.mBinding
            .ckbOnlySpeedingIncome.isChecked();
    s4.c result = new s4.c();
    result.f8970a = false;
    result.f8971b = false;
    s4.a.d = type;
    s4.a.g = (type == 1 || type == 2) && onlyIncomeExpense;
    boolean prefixSheetName = type >= 80;
    String path = (String) this.f1321f;
    java.util.ArrayList<String[]> rows = null;

    if (path.endsWith(".csv")) {
        java.util.ArrayList<String> records = new java.util.ArrayList<String>();
        java.io.BufferedReader reader = null;
        try {
            String encoding = com.bumptech.glide.d.g(type, path);
            if (encoding == null) {
                kotlin.reflect.w.E("Read Default");
                reader = new java.io.BufferedReader(new java.io.FileReader(path));
            } else {
                kotlin.reflect.w.E("Read ".concat(encoding));
                reader = new java.io.BufferedReader(new java.io.InputStreamReader(
                        new java.io.DataInputStream(new java.io.FileInputStream(path)), encoding));
            }
            boolean tabSeparated = "UTF-16 LE".equals(encoding);
            StringBuilder multiline = new StringBuilder();
            boolean continuing = false;
            String line;
            while ((line = reader.readLine()) != null) {
                int unpairedQuotes = 0;
                for (int i = 0; i < line.length(); i++) {
                    if (line.charAt(i) == '"') {
                        if (i < line.length() - 1 && line.charAt(i + 1) == '"') {
                            i++;
                        } else {
                            unpairedQuotes++;
                        }
                    }
                }
                if (!continuing && unpairedQuotes % 2 == 1) {
                    multiline.append(line);
                    continuing = true;
                } else if (continuing && unpairedQuotes % 2 == 1) {
                    multiline.append("\n");
                    multiline.append(line);
                    String record = multiline.toString();
                    if (tabSeparated) {
                        record = record.replace("\t", ",");
                    }
                    records.add(record);
                    multiline.setLength(0);
                    continuing = false;
                } else if (continuing) {
                    multiline.append("\n");
                    multiline.append(line);
                } else {
                    if (tabSeparated) {
                        line = line.replace("\t", ",");
                    }
                    records.add(line);
                }
            }
            if (multiline.length() > 0) {
                String record = multiline.toString();
                if (tabSeparated) {
                    record = record.replace("\t", ",");
                }
                records.add(record);
            }
        } catch (Exception error) {
            error.printStackTrace();
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (java.io.IOException error) {
                    error.printStackTrace();
                }
            }
        }
        if (!k0.a.B(records)) {
            rows = new java.util.ArrayList<String[]>();
            for (String record : records) {
                java.util.ArrayList<String> cells = new java.util.ArrayList<String>();
                StringBuilder cell = new StringBuilder();
                boolean quoted = false;
                for (char character : record.toCharArray()) {
                    if (character == '"') {
                        quoted = !quoted;
                    }
                    if (character == ',' && !quoted) {
                        cells.add(cell.toString());
                        cell = new StringBuilder();
                    } else {
                        cell.append(character);
                    }
                }
                cells.add(cell.toString());
                String[] row = new String[cells.size()];
                for (int i = 0; i < cells.size(); i++) {
                    row[i] = cells.get(i).trim().replaceAll("\"", "");
                }
                rows.add(row);
            }
        }
    } else if (path.endsWith(".xlsx")) {
        rows = new java.util.ArrayList<String[]>();
        try (java.util.zip.ZipFile zip = new java.util.zip.ZipFile(new java.io.File(path))) {
            com.cxincx.jz.setting.export.importer.base.XlsxReader$Workbook workbook =
                    (com.cxincx.jz.setting.export.importer.base.XlsxReader$Workbook)
                    com.cxincx.jz.account.vm.b.s(zip, "xl/workbook.xml",
                            com.cxincx.jz.setting.export.importer.base.XlsxReader$Workbook.class);
            if (workbook == null || workbook.sheets == null || workbook.sheets.sheets == null) {
                kotlin.reflect.w.x("Failed to parse workbook structure");
            } else {
                java.util.List sharedStrings = com.cxincx.jz.account.vm.b.q(zip);
                s4.e styles = com.cxincx.jz.account.vm.b.r(zip);
                for (Object sheetObject : workbook.sheets.sheets) {
                    com.cxincx.jz.setting.export.importer.base.XlsxReader$Sheet sheet =
                            (com.cxincx.jz.setting.export.importer.base.XlsxReader$Sheet) sheetObject;
                    String sheetName = sheet.name;
                    String sheetPath = "xl/worksheets/sheet" + sheet.sheetId + ".xml";
                    com.cxincx.jz.setting.export.importer.base.XlsxReader$Worksheet worksheet =
                            (com.cxincx.jz.setting.export.importer.base.XlsxReader$Worksheet)
                            com.cxincx.jz.account.vm.b.s(zip, sheetPath,
                                    com.cxincx.jz.setting.export.importer.base.XlsxReader$Worksheet.class);
                    if (worksheet == null || worksheet.sheetData == null || worksheet.sheetData.rows == null) {
                        kotlin.reflect.w.K("Skipping empty sheet: " + sheetName);
                    } else {
                        for (Object rowObject : worksheet.sheetData.rows) {
                            com.cxincx.jz.setting.export.importer.base.XlsxReader$Row sourceRow =
                                    (com.cxincx.jz.setting.export.importer.base.XlsxReader$Row) rowObject;
                            if (sourceRow.cells == null || sourceRow.cells.isEmpty()) {
                                continue;
                            }
                            java.util.ArrayList<String> cells = new java.util.ArrayList<String>();
                            if (prefixSheetName) {
                                cells.add(sheetName);
                            }
                            for (Object cellObject : sourceRow.cells) {
                                com.cxincx.jz.setting.export.importer.base.XlsxReader$Cell cell =
                                        (com.cxincx.jz.setting.export.importer.base.XlsxReader$Cell) cellObject;
                                int style;
                                if (cell.style == null || cell.style.isEmpty()) {
                                    style = -1;
                                } else {
                                    try {
                                        style = Integer.parseInt(cell.style);
                                    } catch (NumberFormatException ignoredStyle) {
                                        style = -1;
                                    }
                                }
                                cells.add(com.cxincx.jz.account.vm.b.o(cell, sharedStrings, style, styles));
                            }
                            rows.add(cells.toArray(new String[0]));
                        }
                    }
                }
            }
        } catch (Exception error) {
            kotlin.reflect.w.H(error);
        }
    } else if (path.endsWith(".xls")) {
        rows = new java.util.ArrayList<String[]>();
        try {
            jxl.Workbook workbook = jxl.Workbook.getWorkbook(new java.io.File(path));
            for (jxl.Sheet sheet : workbook.getSheets()) {
                int columns = sheet.getColumns();
                for (int rowIndex = 0; rowIndex < sheet.getRows(); rowIndex++) {
                    String[] row;
                    if (prefixSheetName) {
                        row = new String[columns + 1];
                        row[0] = sheet.getName();
                        for (int column = 0; column < columns; column++) {
                            row[column + 1] = sheet.getCell(column, rowIndex).getContents();
                        }
                    } else {
                        row = new String[columns];
                        for (int column = 0; column < columns; column++) {
                            row[column] = sheet.getCell(column, rowIndex).getContents();
                        }
                    }
                    rows.add(row);
                }
            }
            workbook.close();
        } catch (Exception error) {
            error.printStackTrace();
        }
    }

    if (k0.a.C(rows)) {
        s4.a importer = s4.d.a();
        for (String[] row : rows) {
            if (importer.i(row)) {
                result.f8970a = true;
                s4.a.c = System.currentTimeMillis();
                s4.a.f8965f = rows;
                s4.a.f8964e = bookId;
                if (type == 83) {
                    java.util.HashSet<String> names = new java.util.HashSet<String>();
                    for (String[] candidate : rows) {
                        if (candidate != null && candidate.length >= 11
                                && (candidate[2] == null || !candidate[2].endsWith("日期"))) {
                            names.add(candidate[1]);
                        }
                    }
                    result.f8971b = names.size() > 1;
                }
                break;
            }
        }
    }
    return result;
}

    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: ViewModel */
    /* JADX DEBUG: Multi-variable search result rejected for r8v5, resolved type: ViewModel */
    /* JADX WARN: Multi-variable type inference failed */
    public final void m(Object obj) {
        Object obj2 = this.g;
        XXBaseActivity xXBaseActivity = this.f1320e;
        switch (this.d) {
            case 0:
                xXBaseActivity.dismissLoadingDialog();
                BaseApplication baseApplication = BaseApplication.f1092a;
                int i10 = com.cxincx.jz.R.string.batch_delete_success;
                HashSet hashSet = (HashSet) this.f1321f;
                Toaster.show((CharSequence) baseApplication.getString(i10, Integer.valueOf(hashSet.size())));
                ((BaseBatchEditViewModel) obj2).onBatchComplete(hashSet);
                break;
            case 1:
                s4.c cVar = (s4.c) obj;
                xXBaseActivity.dismissLoadingDialog();
                ImportFragment importFragment = (ImportFragment) obj2;
                if (!cVar.f8970a) {
                    if (((ImportViewModel) importFragment.getViewModel()).getType() != 83) {
                        Toaster.show((CharSequence) importFragment.getString(com.cxincx.jz.R.string.setting_import_data_error, s4.d.b(((ImportViewModel) importFragment.getViewModel()).getType())));
                    } else {
                        Toaster.show((CharSequence) importFragment.getString(com.cxincx.jz.R.string.setting_import_data_error_jz));
                    }
                } else if (!cVar.f8971b) {
                    importFragment.startActivity(new Intent(importFragment.getActivity(), (Class<?>) ImportAccountActivity.class));
                } else {
                    com.cxincx.jz.widget.dialog.d.f(importFragment.getActivity(), importFragment.getString(com.cxincx.jz.R.string.import_jz_tip), importFragment.getString(com.cxincx.jz.R.string.import_jz_tip_content, ((ImportViewModel) importFragment.getViewModel()).getAccountBookEntity().name), importFragment.getString(com.cxincx.jz.R.string.import_jz_tip_btn), new s(20, this));
                }
                break;
            default:
                String str = (String) obj;
                xXBaseActivity.dismissLoadingDialog();
                if (str == null) {
                    Toaster.show(com.cxincx.jz.R.string.setting_export_share_fail);
                } else {
                    try {
                        File file = new File(str);
                        Intent intent = new Intent("android.intent.action.SEND");
                        if (Build.VERSION.SDK_INT >= 24) {
                            intent.putExtra("android.intent.extra.STREAM", FileProvider.getUriForFile(xXBaseActivity, com.cxincx.jz.BuildConfig.APPLICATION_ID + ".fileprovider", file));
                        } else {
                            intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                        }
                        intent.setType((String) obj2);
                        intent.setFlags(268435456);
                        intent.addFlags(1);
                        xXBaseActivity.startActivity(Intent.createChooser(intent, xXBaseActivity.getString(com.cxincx.jz.R.string.setting_export_success_btn)));
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        Toaster.show(com.cxincx.jz.R.string.setting_export_share_fail);
                    }
                }
                break;
        }
    }
}
