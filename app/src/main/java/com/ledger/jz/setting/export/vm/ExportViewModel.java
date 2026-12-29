package com.ledger.jz.setting.export.vm;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import c0.b;
import com.ledger.jz.core.db.h;
import com.ledger.jz.core.db.q;
import com.ledger.base.activity.BaseApplication;
import com.ledger.base.activity.BaseViewModel;
import com.ledger.jz.account.vm.e;
import com.ledger.jz.base.XXBaseActivity;
import com.ledger.jz.detail.vm.DetailPhotoModel;
import com.ledger.jz.entity.AccountBookEntity;
import com.ledger.jz.entity.AppConfigEntity;
import com.ledger.jz.entity.CurrencyEntity;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailEntity_;
import com.ledger.jz.entity.MemberEntity;
import com.ledger.jz.entity.TagEntity;
import com.ledger.jz.setting.currency.c;
import io.objectbox.Property;
import io.objectbox.query.Query;
import io.objectbox.query.QueryBuilder;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import jxl.Workbook;
import jxl.format.Alignment;
import jxl.format.VerticalAlignment;
import jxl.write.Label;
import jxl.write.NumberFormat;
import jxl.write.WritableCellFormat;
import jxl.write.WritableImage;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import kotlin.reflect.w;
import org.apache.log4j.Level;
import org.apache.log4j.spi.LocationInfo;
import com.ledger.jz.core.state.d;
import com.ledger.jz.core.state.l;

/* JADX INFO: loaded from: classes3.dex */
public class ExportViewModel extends BaseViewModel {
    public static final int EXPORT_IMAGE_EXCEL = 1;
    public static final int EXPORT_IMAGE_NONE = 0;
    public static final int EXPORT_IMAGE_ZIP = 2;
    public AccountBookEntity mAccountBookEntity;
    public boolean mAll;
    public final WritableCellFormat mAmountFormat;
    public final WritableCellFormat mCellFormat;
    public final Calendar mEndDate;
    public final ExportConfig mExportConfig;
    public int mExportImage;
    public final String mExportImageDir = BaseApplication.f1092a.getCacheDir() + "/export_images/";
    public final Calendar mStartDate;

    public ExportViewModel() {
        String strSubstring;
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, 0);
        calendar.set(5, 1);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        this.mStartDate = calendar;
        this.mEndDate = Calendar.getInstance();
        this.mExportConfig = ExportConfig.getConfig();
        this.mExportImage = AppConfigEntity.b("export_img_mode", 0);
        this.mCellFormat = new WritableCellFormat();
        this.mAmountFormat = new WritableCellFormat(new NumberFormat("#,##0.00"));
        try {
            this.mCellFormat.setVerticalAlignment(VerticalAlignment.CENTRE);
            this.mCellFormat.setAlignment(Alignment.CENTRE);
            this.mAmountFormat.setVerticalAlignment(VerticalAlignment.CENTRE);
            this.mAmountFormat.setAlignment(Alignment.CENTRE);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void addNumberToSheet(WritableSheet nVar, int i10, int i11, double d) throws Exception {
        nVar.addCell(new jxl.write.Number(i10, i11, d, this.mAmountFormat));
    }

    public int calculateSampleSize(int i10, int i11) {
        int i12 = 1;
        while (true) {
            if (i10 / i12 <= 1000 && i11 / i12 <= 1000) {
                return i12;
            }
            i12 *= 2;
        }
    }

    public void deleteImageDir() {
        l.d(new File(this.mExportImageDir));
    }

    public void exportBorrow(WritableWorkbook oVar) throws Throwable {
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        Property<DetailEntity> property = DetailEntity_.isPre;
        e.d(queryBuilderL, property, false, property);
        queryBuilderL.equal(DetailEntity_.detailType, 3L);
        AccountBookEntity accountBookEntity = this.mAccountBookEntity;
        if (accountBookEntity != null) {
            queryBuilderL.equal(DetailEntity_.accountBookId, accountBookEntity.id);
        }
        if (!this.mAll) {
            queryBuilderL.between(DetailEntity_.time, this.mStartDate.getTime(), this.mEndDate.getTime());
        }
        queryBuilderL.order(DetailEntity_.time, 1);
        queryBuilderL.order(DetailEntity_.id, 1);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        writeBorrow(oVar, listR);
    }

    public void exportIncome(WritableWorkbook oVar, boolean z4) throws Throwable {
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        queryBuilderL.equal(DetailEntity_.detailType, 1L);
        if (z4) {
            queryBuilderL.equal(DetailEntity_.isPre, true);
        } else {
            Property<DetailEntity> property = DetailEntity_.isPre;
            e.d(queryBuilderL, property, false, property);
        }
        AccountBookEntity accountBookEntity = this.mAccountBookEntity;
        if (accountBookEntity != null) {
            queryBuilderL.equal(DetailEntity_.accountBookId, accountBookEntity.id);
        }
        if (!this.mAll) {
            queryBuilderL.between(DetailEntity_.time, this.mStartDate.getTime(), this.mEndDate.getTime());
        }
        queryBuilderL.order(DetailEntity_.time, 1);
        queryBuilderL.order(DetailEntity_.id, 1);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        writeIncome(oVar, listR, z4);
    }

    public void exportSpeeding(WritableWorkbook oVar, boolean z4) throws Throwable {
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        queryBuilderL.equal(DetailEntity_.detailType, 0L);
        if (z4) {
            queryBuilderL.equal(DetailEntity_.isPre, true);
        } else {
            Property<DetailEntity> property = DetailEntity_.isPre;
            e.d(queryBuilderL, property, false, property);
        }
        AccountBookEntity accountBookEntity = this.mAccountBookEntity;
        if (accountBookEntity != null) {
            queryBuilderL.equal(DetailEntity_.accountBookId, accountBookEntity.id);
        }
        if (!this.mAll) {
            queryBuilderL.between(DetailEntity_.time, this.mStartDate.getTime(), this.mEndDate.getTime());
        }
        queryBuilderL.order(DetailEntity_.time, 1);
        queryBuilderL.order(DetailEntity_.id, 1);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        writeSpeeding(oVar, listR, z4);
    }

    public void exportTransfer(WritableWorkbook oVar) throws Throwable {
        QueryBuilder queryBuilderL = h.n(DetailEntity.class).l();
        queryBuilderL.equal(DetailEntity_.isDelete, false);
        Property<DetailEntity> property = DetailEntity_.isPre;
        e.d(queryBuilderL, property, false, property);
        queryBuilderL.equal(DetailEntity_.detailType, 2L);
        AccountBookEntity accountBookEntity = this.mAccountBookEntity;
        if (accountBookEntity != null) {
            queryBuilderL.equal(DetailEntity_.accountBookId, accountBookEntity.id);
        }
        if (!this.mAll) {
            queryBuilderL.between(DetailEntity_.time, this.mStartDate.getTime(), this.mEndDate.getTime());
        }
        queryBuilderL.order(DetailEntity_.time, 1);
        queryBuilderL.order(DetailEntity_.id, 1);
        Query queryD = queryBuilderL.build();
        List listR = queryD.find();
        queryD.close();
        writeTransfer(oVar, listR);
    }

    public String[] getBorrowTitle() {
        ArrayList arrayList = new ArrayList();
        if (this.mExportConfig.book) {
            arrayList.add("账本");
        }
        if (this.mExportConfig.date) {
            arrayList.add("借贷日期");
        }
        ExportConfig exportConfig = this.mExportConfig;
        if (exportConfig.type || exportConfig.itemType) {
            arrayList.add("借贷类别");
        }
        if (this.mExportConfig.amount) {
            arrayList.add("金额");
        }
        if (this.mExportConfig.currency) {
            arrayList.add("币种");
        }
        if (this.mExportConfig.account) {
            arrayList.add("借贷对象");
            arrayList.add("账户");
        }
        if (this.mExportConfig.tag) {
            arrayList.add("标签");
        }
        if (this.mExportConfig.remark) {
            arrayList.add("备注");
        }
        if (this.mExportConfig.picture) {
            arrayList.add("图片名（请在本地或云盘的备份文件夹中查看）");
        }
        if (this.mExportConfig.link) {
            arrayList.add("关联标记");
        }
        if (this.mExportImage == 1) {
            arrayList.add("图片");
        }
        return k0.a.L(arrayList);
    }

    public static String getExportDir() {
        StringBuilder sb = new StringBuilder();
        sb.append(b.h());
        String str = File.separator;
        sb.append(str);
        sb.append(BaseApplication.f1092a.getString(com.ledger.jz.R.string.app_name));
        sb.append(str);
        sb.append("账单导出");
        return sb.toString();
    }

    public String getExportFileName() {
        AccountBookEntity accountBookEntity = this.mAccountBookEntity;
        String str = accountBookEntity != null ? accountBookEntity.name : "全部账本";
        if (this.mAll) {
            StringBuilder sbX = androidx.appcompat.app.f.x("记账_", str, "_");
            sbX.append(o1.h.j(System.currentTimeMillis(), "yyyy-MM-dd_HHmmss"));
            sbX.append(".xls");
            return sbX.toString();
        }
        StringBuilder sbX2 = androidx.appcompat.app.f.x("记账_", str, "_");
        sbX2.append(o1.h.v(this.mStartDate.getTimeInMillis()));
        sbX2.append("至");
        sbX2.append(o1.h.v(this.mEndDate.getTimeInMillis()));
        sbX2.append("_");
        sbX2.append(System.currentTimeMillis());
        sbX2.append(".xls");
        return sbX2.toString();
    }

    public String[] getIncomeTitle() {
        ArrayList arrayList = new ArrayList();
        if (this.mExportConfig.book) {
            arrayList.add("账本");
        }
        if (this.mExportConfig.date) {
            arrayList.add("收入日期");
        }
        if (this.mExportConfig.type) {
            arrayList.add("收入大类");
        }
        if (this.mExportConfig.itemType) {
            arrayList.add("收入小类");
        }
        if (this.mExportConfig.amount) {
            arrayList.add("收入金额");
        }
        if (this.mExportConfig.currency) {
            arrayList.add("币种");
        }
        if (this.mExportConfig.account) {
            arrayList.add("收入账户");
        }
        if (this.mExportConfig.refund) {
            arrayList.add("退款");
            arrayList.add("退款账户");
        }
        if (this.mExportConfig.shop) {
            arrayList.add("商家");
        }
        if (this.mExportConfig.member) {
            arrayList.add("角色");
        }
        if (this.mExportConfig.bx) {
            arrayList.add("报销");
        }
        if (this.mExportConfig.include) {
            arrayList.add("收支统计设置");
        }
        if (this.mExportConfig.budget) {
            arrayList.add("预算统计设置");
        }
        if (this.mExportConfig.tag) {
            arrayList.add("标签");
        }
        if (this.mExportConfig.remark) {
            arrayList.add("备注");
        }
        if (this.mExportConfig.picture) {
            arrayList.add("图片名（请在本地或云盘的备份文件夹中查看）");
        }
        if (this.mExportConfig.link) {
            arrayList.add("关联标记");
        }
        if (this.mExportImage == 1) {
            arrayList.add("图片");
        }
        return k0.a.L(arrayList);
    }

    public String[] getSpeedingTitle() {
        ArrayList arrayList = new ArrayList();
        if (this.mExportConfig.book) {
            arrayList.add("账本");
        }
        if (this.mExportConfig.date) {
            arrayList.add("支出日期");
        }
        if (this.mExportConfig.type) {
            arrayList.add("支出大类");
        }
        if (this.mExportConfig.itemType) {
            arrayList.add("支出小类");
        }
        if (this.mExportConfig.amount) {
            arrayList.add("支出金额");
        }
        if (this.mExportConfig.account) {
            arrayList.add("支出账户");
        }
        if (this.mExportConfig.preferential) {
            arrayList.add("优惠");
        }
        if (this.mExportConfig.refund) {
            arrayList.add("退款");
            arrayList.add("退款账户");
        }
        if (this.mExportConfig.currency) {
            arrayList.add("币种");
        }
        if (this.mExportConfig.shop) {
            arrayList.add("商家");
        }
        if (this.mExportConfig.member) {
            arrayList.add("角色");
        }
        if (this.mExportConfig.bx) {
            arrayList.add("报销");
        }
        if (this.mExportConfig.include) {
            arrayList.add("收支统计设置");
        }
        if (this.mExportConfig.budget) {
            arrayList.add("预算统计设置");
        }
        if (this.mExportConfig.tag) {
            arrayList.add("标签");
        }
        if (this.mExportConfig.remark) {
            arrayList.add("备注");
        }
        if (this.mExportConfig.picture) {
            arrayList.add("图片名（可在本地或云盘的备份文件夹中查看）");
        }
        if (this.mExportConfig.link) {
            arrayList.add("关联标记");
        }
        if (this.mExportImage == 1) {
            arrayList.add("图片");
        }
        return k0.a.L(arrayList);
    }

    public String getTime(long j3) {
        return d.J ? o1.h.v(j3) : o1.h.y(j3);
    }

    public String[] getTransferTitle() {
        ArrayList arrayList = new ArrayList();
        if (this.mExportConfig.book) {
            arrayList.add("账本");
        }
        if (this.mExportConfig.date) {
            arrayList.add("转账日期");
        }
        ExportConfig exportConfig = this.mExportConfig;
        if (exportConfig.type || exportConfig.itemType) {
            arrayList.add("转账类别");
        }
        if (this.mExportConfig.amount) {
            arrayList.add("金额");
        }
        if (this.mExportConfig.currency) {
            arrayList.add("币种");
        }
        if (this.mExportConfig.account) {
            arrayList.add("转出账户");
            arrayList.add("转入账户");
        }
        if (this.mExportConfig.tag) {
            arrayList.add("标签");
        }
        if (this.mExportConfig.remark) {
            arrayList.add("备注");
        }
        if (this.mExportConfig.picture) {
            arrayList.add("图片名（请在本地或云盘的备份文件夹中查看）");
        }
        if (this.mExportConfig.link) {
            arrayList.add("关联标记");
        }
        if (this.mExportImage == 1) {
            arrayList.add("图片");
        }
        return k0.a.L(arrayList);
    }

    public void initImageDir() {
        deleteImageDir();
        l.b(this.mExportImageDir);
    }

    public void initTitle(WritableSheet nVar, String[] strArr) throws Exception {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (strArr[i10].startsWith("图片名")) {
                nVar.setColumnView(i10, 36);
            } else {
                nVar.setColumnView(i10, 18);
            }
            nVar.addCell(new Label(i10, 0, strArr[i10], this.mCellFormat));
        }
    }

    public byte[] readAndCompressImage(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(str, options);
            int iCalculateSampleSize = calculateSampleSize(options.outWidth, options.outHeight);
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = iCalculateSampleSize;
            options2.inPreferredConfig = Bitmap.Config.RGB_565;
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options2);
            if (bitmapDecodeFile == null) {
                return null;
            }
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
                return byteArray;
            } catch (Exception unused2) {
            } catch (Throwable th) {
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (Exception unused4) {
            byteArrayOutputStream = null;
        }
        if (byteArrayOutputStream != null) {
            try {
                byteArrayOutputStream.close();
            } catch (IOException unused5) {
            }
        }
        return null;
    }

    public static void shareFile(XXBaseActivity<?> xXBaseActivity, String str, String str2) {
        xXBaseActivity.showLoadingDialog(com.ledger.jz.R.string.setting_export_sharing);
        new com.ledger.jz.detail.base.d(xXBaseActivity, str, str2).f(new Void[0]);
    }

    public void writeBorrow(WritableWorkbook oVar, List<DetailEntity> list) throws Throwable {
        int i10;
        int i11;
        ExportViewModel exportViewModel;
        Label eVar;
        Label eVar2;
        WritableSheet q2VarD = oVar.createSheet("借贷", 3);
        String[] borrowTitle = getBorrowTitle();
        if (borrowTitle != null) {
            initTitle(q2VarD, borrowTitle);
            if (k0.a.C(list) && !com.ledger.jz.utils.a.f2408b) {
                int size = list.size();
                int i12 = 0;
                while (i12 < size) {
                    DetailEntity detailEntity = list.get(i12);
                    int i13 = i12 + 1;
                    if (this.mExportConfig.book) {
                        q2VarD.addCell(new Label(0, i13, detailEntity.f().name, this.mCellFormat));
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    if (this.mExportConfig.date) {
                        q2VarD.addCell(new Label(i10, i13, getTime(detailEntity.time.getTime()), this.mCellFormat));
                        i10++;
                    }
                    ExportConfig exportConfig = this.mExportConfig;
                    if (exportConfig.type || exportConfig.itemType) {
                        i11 = i10 + 1;
                        q2VarD.addCell(new Label(i10, i13, detailEntity.itemTypeName, this.mCellFormat));
                    } else {
                        i11 = i10;
                    }
                    if (this.mExportConfig.amount) {
                        exportViewModel = this;
                        exportViewModel.addNumberToSheet(q2VarD, i11, i13, detailEntity.h());
                        i11++;
                    } else {
                        exportViewModel = this;
                    }
                    if (exportViewModel.mExportConfig.currency) {
                        int i14 = detailEntity.currency;
                        CurrencyEntity currencyEntity = CurrencyEntity.RMB;
                        q2VarD.addCell(new Label(i11, i13, c.d(i14).name, exportViewModel.mCellFormat));
                        i11++;
                    }
                    if (exportViewModel.mExportConfig.account) {
                        if ("借入".equals(detailEntity.itemTypeName) || "收款".equals(detailEntity.itemTypeName)) {
                            int i15 = i11 + 1;
                            q2VarD.addCell(new Label(i11, i13, detailEntity.account.getTarget().name, exportViewModel.mCellFormat));
                            i11 += 2;
                            eVar2 = new Label(i15, i13, detailEntity.account2.getTarget().name, exportViewModel.mCellFormat);
                        } else {
                            int i16 = i11 + 1;
                            q2VarD.addCell(new Label(i11, i13, detailEntity.account2.getTarget().name, exportViewModel.mCellFormat));
                            i11 += 2;
                            eVar2 = new Label(i16, i13, detailEntity.account.getTarget().name, exportViewModel.mCellFormat);
                        }
                        q2VarD.addCell(eVar2);
                    }
                    if (exportViewModel.mExportConfig.tag) {
                        q2VarD.addCell(new Label(i11, i13, TagEntity.i(detailEntity.tags), exportViewModel.mCellFormat));
                        i11++;
                    }
                    if (exportViewModel.mExportConfig.remark) {
                        int i17 = i11 + 1;
                        String str = detailEntity.remark;
                        q2VarD.addCell(new Label(i11, i13, str == null ? "" : o1.a.u(str), exportViewModel.mCellFormat));
                        i11 = i17;
                    }
                    if (exportViewModel.mExportConfig.picture) {
                        detailEntity.z();
                        if (detailEntity.photo != null) {
                            eVar = new Label(i11, i13, detailEntity.photo.a(), exportViewModel.mCellFormat);
                            i11++;
                        } else {
                            eVar = new Label(i11, i13, "", exportViewModel.mCellFormat);
                            i11++;
                        }
                        q2VarD.addCell(eVar);
                    }
                    if (exportViewModel.mExportConfig.link) {
                        q2VarD.addCell(new Label(i11, i13, detailEntity.k(), exportViewModel.mCellFormat));
                        i11++;
                    }
                    writeImage(q2VarD, i11, i13, detailEntity);
                    i12 = i13;
                }
            }
        }
    }

    public void writeImage(WritableSheet nVar, int i10, int i11, DetailEntity detailEntity) throws Throwable {
        ArrayList<String> arrayList;
        String strSubstring;
        boolean z4;
        if (this.mExportImage == 0 || com.ledger.jz.utils.a.f2408b) {
            return;
        }
        if (detailEntity.photo == null) {
            detailEntity.z();
        }
        DetailPhotoModel detailPhotoModel = detailEntity.photo;
        if (detailPhotoModel != null) {
            if (k0.a.C(detailPhotoModel.f1543s)) {
                arrayList = new ArrayList(detailPhotoModel.f1543s.size());
                int size = detailPhotoModel.f1543s.size();
                for (int i12 = 0; i12 < size; i12++) {
                    if (!detailPhotoModel.f1543s.get(i12).startsWith("http")) {
                        arrayList.add(h1.a.r(detailPhotoModel.f1543s.get(i12)));
                    }
                }
            } else {
                arrayList = null;
            }
            if (k0.a.C(arrayList)) {
                if (this.mExportImage != 1) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        File file = new File((String) it.next());
                        File file2 = new File(this.mExportImageDir + file.getName());
                        try {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            FileOutputStream fileOutputStream = new FileOutputStream(file2);
                            try {
                                byte[] bArr = new byte[8192];
                                while (true) {
                                    int i13 = fileInputStream.read(bArr);
                                    if (i13 == -1) {
                                        break;
                                    } else {
                                        fileOutputStream.write(bArr, 0, i13);
                                    }
                                }
                                fileOutputStream.flush();
                                com.ledger.jz.core.db.a.b(fileInputStream);
                                com.ledger.jz.core.db.a.b(fileOutputStream);
                            } catch (Throwable th) {
                                com.ledger.jz.core.db.a.b(fileInputStream);
                                com.ledger.jz.core.db.a.b(fileOutputStream);
                                throw th;
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    return;
                }
                for (String str : arrayList) {
                    WritableSheet q2Var = nVar;
                    q2Var.setColumnView(i10, 20);
                    q2Var.setRowView(i11, 5000);
                    byte[] andCompressImage = readAndCompressImage(str);
                    if (andCompressImage != null) {
                        int i14 = i10 + 1;
                        q2Var.addImage(new WritableImage(i10, i11, 1.0d, 1.0d, andCompressImage));
                        i10 = i14;
                    }
                }
            }
        }
    }

    public void writeIncome(WritableWorkbook oVar, List<DetailEntity> list, boolean z4) throws Throwable {
        int i10;
        int i11;
        ExportViewModel exportViewModel;
        Label eVar;
        int i12;
        int i13;
        WritableSheet q2VarD = oVar.createSheet(z4 ? "应收款" : "收入", z4 ? 5 : 1);
        String[] incomeTitle = getIncomeTitle();
        if (incomeTitle != null) {
            initTitle(q2VarD, incomeTitle);
            if (k0.a.C(list) && !com.ledger.jz.utils.a.f2408b) {
                int size = list.size();
                int i14 = 0;
                while (i14 < size) {
                    DetailEntity detailEntity = list.get(i14);
                    int i15 = i14 + 1;
                    if (this.mExportConfig.book) {
                        q2VarD.addCell(new Label(0, i15, detailEntity.f().name, this.mCellFormat));
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    if (this.mExportConfig.date) {
                        q2VarD.addCell(new Label(i10, i15, getTime(detailEntity.time.getTime()), this.mCellFormat));
                        i10++;
                    }
                    if (this.mExportConfig.type) {
                        q2VarD.addCell(new Label(i10, i15, detailEntity.typeName, this.mCellFormat));
                        i10++;
                    }
                    if (this.mExportConfig.itemType) {
                        i11 = i10 + 1;
                        q2VarD.addCell(new Label(i10, i15, detailEntity.itemTypeName, this.mCellFormat));
                    } else {
                        i11 = i10;
                    }
                    if (this.mExportConfig.amount) {
                        exportViewModel = this;
                        exportViewModel.addNumberToSheet(q2VarD, i11, i15, detailEntity.h());
                        i11++;
                    } else {
                        exportViewModel = this;
                    }
                    if (exportViewModel.mExportConfig.currency) {
                        int i16 = detailEntity.currency;
                        CurrencyEntity currencyEntity = CurrencyEntity.RMB;
                        q2VarD.addCell(new Label(i11, i15, c.d(i16).name, exportViewModel.mCellFormat));
                        i11++;
                    }
                    if (exportViewModel.mExportConfig.account) {
                        q2VarD.addCell(new Label(i11, i15, detailEntity.account.getTarget().name, exportViewModel.mCellFormat));
                        i11++;
                    }
                    if (exportViewModel.mExportConfig.refund) {
                        if (detailEntity.refundAmount > 0.0d) {
                            i13 = i11 + 1;
                            exportViewModel.addNumberToSheet(q2VarD, i11, i15, detailEntity.m());
                        } else {
                            q2VarD.addCell(new Label(i11, i15, "", exportViewModel.mCellFormat));
                            i13 = i11 + 1;
                        }
                        StringBuilder sb = new StringBuilder();
                        if (detailEntity.refundAmount > 0.0d) {
                            List<DetailEntity> listA = q.A(detailEntity.id, false);
                            if (k0.a.C(listA)) {
                                for (DetailEntity detailEntity2 : listA) {
                                    sb.append(detailEntity2.account.getTarget().name);
                                    sb.append(":");
                                    sb.append(com.ledger.jz.utils.b.a(detailEntity2.amount));
                                    sb.append("(");
                                    sb.append(getTime(detailEntity2.time.getTime()));
                                    sb.append(");");
                                }
                            }
                        }
                        q2VarD.addCell(new Label(i13, i15, sb.toString(), exportViewModel.mCellFormat));
                        i11 = i13 + 1;
                    }
                    if (exportViewModel.mExportConfig.shop) {
                        String strN = detailEntity.n();
                        int i17 = i11 + 1;
                        if (strN == null) {
                            strN = "";
                        }
                        q2VarD.addCell(new Label(i11, i15, strN, exportViewModel.mCellFormat));
                        i11 = i17;
                    }
                    if (exportViewModel.mExportConfig.member) {
                        q2VarD.addCell(new Label(i11, i15, MemberEntity.h(detailEntity), exportViewModel.mCellFormat));
                        i11++;
                    }
                    if (exportViewModel.mExportConfig.bx) {
                        int i18 = i11 + 1;
                        q2VarD.addCell(new Label(i11, i15, detailEntity.bx == 2 ? "报销款" : "", exportViewModel.mCellFormat));
                        i11 = i18;
                    }
                    if (exportViewModel.mExportConfig.include) {
                        int i19 = i11 + 1;
                        q2VarD.addCell(new Label(i11, i15, detailEntity.isNotInclude ? "不计入收支" : "", exportViewModel.mCellFormat));
                        i11 = i19;
                    }
                    if (exportViewModel.mExportConfig.budget) {
                        int i20 = i11 + 1;
                        q2VarD.addCell(new Label(i11, i15, detailEntity.isReimbursement ? "不计入预算" : "", exportViewModel.mCellFormat));
                        i11 = i20;
                    }
                    if (exportViewModel.mExportConfig.tag) {
                        q2VarD.addCell(new Label(i11, i15, TagEntity.i(detailEntity.tags), exportViewModel.mCellFormat));
                        i11++;
                    }
                    if (exportViewModel.mExportConfig.remark) {
                        int i21 = i11 + 1;
                        String str = detailEntity.remark;
                        q2VarD.addCell(new Label(i11, i15, str == null ? "" : o1.a.u(str), exportViewModel.mCellFormat));
                        i11 = i21;
                    }
                    if (exportViewModel.mExportConfig.picture) {
                        detailEntity.z();
                        if (detailEntity.photo != null) {
                            i12 = i11 + 1;
                            eVar = new Label(i11, i15, detailEntity.photo.a(), exportViewModel.mCellFormat);
                        } else {
                            i12 = i11 + 1;
                            eVar = new Label(i11, i15, "", exportViewModel.mCellFormat);
                        }
                        i11 = i12;
                        q2VarD.addCell(eVar);
                    }
                    if (exportViewModel.mExportConfig.link) {
                        q2VarD.addCell(new Label(i11, i15, detailEntity.k(), exportViewModel.mCellFormat));
                        i11++;
                    }
                    writeImage(q2VarD, i11, i15, detailEntity);
                    i14 = i15;
                }
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:127:0x02ed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.ledger.jz.setting.export.vm.ExportViewModel] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v100 */
    /* JADX WARN: Type inference failed for: r2v101 */
    /* JADX WARN: Type inference failed for: r2v102 */
    /* JADX WARN: Type inference failed for: r2v103 */
    /* JADX WARN: Type inference failed for: r2v104 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27, types: [int] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r2v95 */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r2v99 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    // Verified restoration copied from java-methods/com/ledger/jz/setting/export/vm/ExportViewModel.java; raw DEX member names.
    // Restoration source copied from java-methods/com/ledger/jz/setting/export/vm/ExportViewModel.java; raw DEX member names. See current build validation report.
    public void writeSpeeding(WritableWorkbook workbook, List<DetailEntity> details, boolean payable) throws Throwable {
    WritableSheet sheet = workbook.createSheet(payable ? "应付款" : "支出", payable ? 4 : 0);
    String[] titles = getSpeedingTitle();
    if (titles == null) {
        return;
    }
    initTitle(sheet, titles);
    if (!k0.a.C(details) || com.ledger.jz.utils.a.f2408b) {
        return;
    }
    int size = details.size();
    for (int index = 0; index < size; index++) {
        DetailEntity detail = details.get(index);
        int row = index + 1;
        int column = 0;
        if (this.mExportConfig.book) {
            sheet.addCell(new Label(column++, row, detail.f().name, this.mCellFormat));
        }
        if (this.mExportConfig.date) {
            sheet.addCell(new Label(column++, row, getTime(detail.time.getTime()), this.mCellFormat));
        }
        if (this.mExportConfig.type) {
            sheet.addCell(new Label(column++, row, detail.typeName, this.mCellFormat));
        }
        if (this.mExportConfig.itemType) {
            sheet.addCell(new Label(column++, row, detail.itemTypeName, this.mCellFormat));
        }
        if (this.mExportConfig.amount) {
            addNumberToSheet(sheet, column++, row, detail.h());
        }
        if (this.mExportConfig.account) {
            sheet.addCell(new Label(column++, row,
                    ((com.ledger.jz.entity.AccountEntity) detail.account.getTarget()).name, this.mCellFormat));
        }
        if (this.mExportConfig.preferential) {
            double preferential = detail.preferentialAmount;
            sheet.addCell(new Label(column++, row,
                    preferential > 0.0d ? com.ledger.jz.utils.b.a(preferential) : "",
                    this.mCellFormat));
        }
        if (this.mExportConfig.refund) {
            if (detail.refundAmount > 0.0d) {
                addNumberToSheet(sheet, column++, row, detail.m());
            } else {
                sheet.addCell(new Label(column++, row, "", this.mCellFormat));
            }
            StringBuilder refundDescription = new StringBuilder();
            if (detail.refundAmount > 0.0d) {
                List<DetailEntity> refunds = com.ledger.jz.core.db.q.A(detail.id, false);
                if (k0.a.C(refunds)) {
                    for (DetailEntity refund : refunds) {
                        refundDescription.append(((com.ledger.jz.entity.AccountEntity) refund.account.getTarget()).name);
                        refundDescription.append(":");
                        refundDescription.append(com.ledger.jz.utils.b.a(refund.amount));
                        refundDescription.append("(");
                        refundDescription.append(getTime(refund.time.getTime()));
                        refundDescription.append(");");
                    }
                }
            }
            sheet.addCell(new Label(column++, row, refundDescription.toString(), this.mCellFormat));
        }
        if (this.mExportConfig.currency) {
            CurrencyEntity initializationMarker = CurrencyEntity.RMB;
            sheet.addCell(new Label(column++, row,
                    com.ledger.jz.setting.currency.c.d(detail.currency).name, this.mCellFormat));
        }
        if (this.mExportConfig.shop) {
            String shop = detail.n();
            sheet.addCell(new Label(column++, row, shop == null ? "" : shop, this.mCellFormat));
        }
        if (this.mExportConfig.member) {
            sheet.addCell(new Label(column++, row, MemberEntity.h(detail), this.mCellFormat));
        }
        if (this.mExportConfig.bx) {
            String reimbursement;
            if (detail.bx == 1) {
                double reimbursed = detail.bxCurrencyAmount;
                if (reimbursed > 0.0d) {
                    double remaining = Math.max(0.0d,
                            (detail.currencyAmount - reimbursed) - detail.refundCurrencyAmount);
                    BaseApplication application = BaseApplication.f1092a;
                    int label = com.ledger.jz.R.string.bx_finish_wait;
                    String formatted = com.ledger.jz.utils.b.a(remaining);
                    String amount = com.ledger.jz.utils.b.c(detail.currency, formatted);
                    Object[] values = new Object[1];
                    values[0] = amount;
                    reimbursement = application.getString(label, values);
                } else {
                    reimbursement = BaseApplication.f1092a.getString(com.ledger.jz.R.string.bx_wait);
                }
            } else if (detail.bx == 2) {
                reimbursement = BaseApplication.f1092a.getString(com.ledger.jz.R.string.bx_finish);
            } else {
                reimbursement = BaseApplication.f1092a.getString(com.ledger.jz.R.string.bx_none);
            }
            sheet.addCell(new Label(column++, row, reimbursement, this.mCellFormat));
        }
        if (this.mExportConfig.include) {
            sheet.addCell(new Label(column++, row, detail.isNotInclude ? "不计入收支" : "", this.mCellFormat));
        }
        if (this.mExportConfig.budget) {
            sheet.addCell(new Label(column++, row, detail.isReimbursement ? "不计入预算" : "", this.mCellFormat));
        }
        if (this.mExportConfig.tag) {
            sheet.addCell(new Label(column++, row, TagEntity.i(detail.tags), this.mCellFormat));
        }
        if (this.mExportConfig.remark) {
            String remark = detail.remark;
            sheet.addCell(new Label(column++, row, remark == null ? "" : o1.a.u(remark), this.mCellFormat));
        }
        if (this.mExportConfig.picture) {
            detail.z();
            sheet.addCell(new Label(column++, row, detail.photo == null ? "" : detail.photo.a(), this.mCellFormat));
        }
        if (this.mExportConfig.link) {
            sheet.addCell(new Label(column++, row, detail.k(), this.mCellFormat));
        }
        writeImage(sheet, column, row, detail);
    }
}

    public void writeTransfer(WritableWorkbook oVar, List<DetailEntity> list) throws Throwable {
        int i10;
        int i11;
        ExportViewModel exportViewModel;
        Label eVar;
        WritableSheet q2VarD = oVar.createSheet("转账", 2);
        String[] transferTitle = getTransferTitle();
        if (transferTitle != null) {
            initTitle(q2VarD, transferTitle);
            if (k0.a.C(list) && !com.ledger.jz.utils.a.f2408b) {
                int size = list.size();
                int i12 = 0;
                while (i12 < size) {
                    DetailEntity detailEntity = list.get(i12);
                    int i13 = i12 + 1;
                    if (this.mExportConfig.book) {
                        q2VarD.addCell(new Label(0, i13, detailEntity.f().name, this.mCellFormat));
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    if (this.mExportConfig.date) {
                        q2VarD.addCell(new Label(i10, i13, getTime(detailEntity.time.getTime()), this.mCellFormat));
                        i10++;
                    }
                    ExportConfig exportConfig = this.mExportConfig;
                    if (exportConfig.type || exportConfig.itemType) {
                        q2VarD.addCell(new Label(i10, i13, detailEntity.itemTypeName, this.mCellFormat));
                        i11 = i10 + 1;
                    } else {
                        i11 = i10;
                    }
                    if (this.mExportConfig.amount) {
                        exportViewModel = this;
                        exportViewModel.addNumberToSheet(q2VarD, i11, i13, detailEntity.h());
                        i11++;
                    } else {
                        exportViewModel = this;
                    }
                    if (exportViewModel.mExportConfig.currency) {
                        int i14 = detailEntity.currency;
                        CurrencyEntity currencyEntity = CurrencyEntity.RMB;
                        q2VarD.addCell(new Label(i11, i13, c.d(i14).name, exportViewModel.mCellFormat));
                        i11++;
                    }
                    if (exportViewModel.mExportConfig.account) {
                        int i15 = i11 + 1;
                        q2VarD.addCell(new Label(i11, i13, detailEntity.account.getTarget().name, exportViewModel.mCellFormat));
                        i11 += 2;
                        q2VarD.addCell(new Label(i15, i13, detailEntity.account2.getTarget().name, exportViewModel.mCellFormat));
                    }
                    if (exportViewModel.mExportConfig.tag) {
                        q2VarD.addCell(new Label(i11, i13, TagEntity.i(detailEntity.tags), exportViewModel.mCellFormat));
                        i11++;
                    }
                    if (exportViewModel.mExportConfig.remark) {
                        int i16 = i11 + 1;
                        String str = detailEntity.remark;
                        q2VarD.addCell(new Label(i11, i13, str == null ? "" : o1.a.u(str), exportViewModel.mCellFormat));
                        i11 = i16;
                    }
                    if (exportViewModel.mExportConfig.picture) {
                        detailEntity.z();
                        if (detailEntity.photo != null) {
                            eVar = new Label(i11, i13, detailEntity.photo.a(), exportViewModel.mCellFormat);
                            i11++;
                        } else {
                            eVar = new Label(i11, i13, "", exportViewModel.mCellFormat);
                            i11++;
                        }
                        q2VarD.addCell(eVar);
                    }
                    if (exportViewModel.mExportConfig.link) {
                        q2VarD.addCell(new Label(i11, i13, detailEntity.k(), exportViewModel.mCellFormat));
                        i11++;
                    }
                    writeImage(q2VarD, i11, i13, detailEntity);
                    i12 = i13;
                }
            }
        }
    }

    public void zipImage(String str) {
        if (this.mExportImage != 2) {
            return;
        }
        File file = new File(this.mExportImageDir);
        if (!file.exists() || l.r(file)) {
            return;
        }
        String strReplace = str.replace(".xls", "_图片.zip");
        String str2 = this.mExportImageDir;
        com.ledger.jz.utils.b.v(str2, strReplace);
        h9.a aVar = new h9.a(strReplace);
        try {
            try {
                aVar.b(new File(str2));
            } catch (Exception e2) {
                w.H(e2);
            }
            com.ledger.jz.utils.b.h(aVar);
            t2.a.e(strReplace);
        } catch (Throwable th) {
            com.ledger.jz.utils.b.h(aVar);
            throw th;
        }
    }

    public String export() {
        initImageDir();
        String str = getExportDir() + File.separator + getExportFileName();
        try {
            try {
                File fileC = l.c(str);
                if (fileC != null) {
                    WritableWorkbook r2VarF = jxl.Workbook.createWorkbook(fileC);
                    exportSpeeding(r2VarF, false);
                    exportIncome(r2VarF, false);
                    exportTransfer(r2VarF);
                    exportBorrow(r2VarF);
                    exportSpeeding(r2VarF, true);
                    exportIncome(r2VarF, true);
                    r2VarF.write();
                    r2VarF.close();
                    t2.a.e(str);
                    return str;
                }
            } catch (Throwable e2) {
                d3.b.f(e2);
            }
            return null;
        } finally {
            zipImage(str);
            deleteImageDir();
        }
    }

    public String exportBatch(HashSet<DetailEntity> hashSet) {
        initImageDir();
        String str = getExportDir() + File.separator + "记账_批量导出_" + o1.h.j(System.currentTimeMillis(), "yyyy-MM-dd_HHmmss") + ".xls";
        try {
            try {
                File fileC = l.c(str);
                if (fileC != null) {
                    WritableWorkbook r2VarF = jxl.Workbook.createWorkbook(fileC);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList<DetailEntity> arrayList7 = new ArrayList(hashSet.size());
                    arrayList7.addAll(hashSet);
                    Collections.sort(arrayList7, new com.airbnb.lottie.parser.moshi.c(16));
                    for (DetailEntity detailEntity : arrayList7) {
                        if (detailEntity != null) {
                            int i10 = detailEntity.detailType;
                            if (i10 == 0) {
                                if (detailEntity.isPre) {
                                    arrayList5.add(detailEntity);
                                } else {
                                    arrayList.add(detailEntity);
                                }
                            } else if (i10 == 1) {
                                if (detailEntity.isPre) {
                                    arrayList6.add(detailEntity);
                                } else {
                                    arrayList2.add(detailEntity);
                                }
                            } else if (i10 == 2) {
                                arrayList3.add(detailEntity);
                            } else if (i10 == 3) {
                                arrayList4.add(detailEntity);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        writeSpeeding(r2VarF, arrayList, false);
                    }
                    if (!arrayList2.isEmpty()) {
                        writeIncome(r2VarF, arrayList2, false);
                    }
                    if (!arrayList3.isEmpty()) {
                        writeTransfer(r2VarF, arrayList3);
                    }
                    if (!arrayList4.isEmpty()) {
                        writeBorrow(r2VarF, arrayList4);
                    }
                    if (!arrayList5.isEmpty()) {
                        writeSpeeding(r2VarF, arrayList5, true);
                    }
                    if (!arrayList6.isEmpty()) {
                        writeIncome(r2VarF, arrayList6, true);
                    }
                    r2VarF.write();
                    r2VarF.close();
                    t2.a.e(str);
                    return str;
                }
            } catch (Throwable e2) {
                d3.b.f(e2);
            }
            return null;
        } finally {
            zipImage(str);
            deleteImageDir();
        }
    }

    public Calendar getEndDate() {
        return this.mEndDate;
    }

    public ExportConfig getExportConfig() {
        return this.mExportConfig;
    }

    public int getExportImage() {
        return this.mExportImage;
    }

    public Calendar getStartDate() {
        return this.mStartDate;
    }
    public void loadData() {
    }

    public void setAccountBookEntity(AccountBookEntity accountBookEntity) {
        this.mAccountBookEntity = accountBookEntity;
    }

    public void setAll(boolean z4) {
        this.mAll = z4;
    }

    public void setExportImage(int i10) {
        this.mExportImage = i10;
        AppConfigEntity.d(Integer.valueOf(i10), "export_img_mode");
    }

    public boolean verifyValidCount(HashSet<DetailEntity> hashSet) {
        if (hashSet != null && !hashSet.isEmpty()) {
            Iterator<DetailEntity> it = hashSet.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (it.next().detailType != 4) {
                    i10++;
                }
                if (i10 > 0) {
                    break;
                }
            }
            if (i10 > 0) {
                return true;
            }
        }
        return false;
    }
}
