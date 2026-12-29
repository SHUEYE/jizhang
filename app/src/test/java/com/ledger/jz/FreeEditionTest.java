package com.ledger.jz;

import android.app.Application;
import android.widget.TextView;
import androidx.test.core.app.ApplicationProvider;
import com.ledger.base.activity.BaseApplication;
import com.ledger.jz.about.FreeEditionActivity;
import com.ledger.jz.setting.auto.service.AutoConfig;
import com.ledger.jz.setting.backup.worker.BackupDatabaseCopy;
import java.io.File;
import java.nio.file.Files;
import java.util.Arrays;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;

@RunWith(RobolectricTestRunner.class)
@Config(sdk=34, application=Application.class)
public class FreeEditionTest {
    @Before public void setUp() {
        Application application=ApplicationProvider.getApplicationContext();
        BaseApplication.f1092a=new BaseApplication() {
            @Override public void a() {}
            @Override public File getFilesDir() { return application.getFilesDir(); }
            @Override public android.content.Context getApplicationContext() { return application; }
            @Override public android.content.res.Resources getResources() { return application.getResources(); }
            @Override public android.content.SharedPreferences getSharedPreferences(String name,int mode) { return application.getSharedPreferences(name,mode); }
        };
    }

    @Test public void freeInformationScreenStartsWithoutPurchaseConfiguration() {
        FreeEditionActivity activity=Robolectric.buildActivity(FreeEditionActivity.class).setup().get();
        android.view.ViewGroup content=activity.findViewById(android.R.id.content);
        TextView text=(TextView)content.getChildAt(0);
        Assert.assertTrue(text.getText().toString().contains("免费开源版"));
        Assert.assertEquals(0,activity.getSupportFragmentManager().getBackStackEntryCount());
        activity.finish();
    }

    @Test public void applicationPurchaseSdkAndOrderScreensAreAbsent() throws Exception {
        for(String name:new String[]{"com.alipay.sdk.app.PayTask","com.tencent.mm.opensdk.openapi.WXAPIFactory","com.ledger.jz.z.pay.PayActivity","com.ledger.jz.z.pay.OrderModel","l1.b","d0.h","c1.c"}) {
            try { Class.forName(name);Assert.fail("Purchase class remains: "+name); }
            catch(ClassNotFoundException expected) { }
        }
    }

    @Test public void paymentApplicationRecognitionRemainsAvailable() {
        java.util.List<String> packages=Arrays.asList(new AutoConfig().getSupportPackages());
        Assert.assertTrue(packages.contains("com.tencent.mm"));
        Assert.assertTrue(packages.contains("com.eg.android.AlipayGphone"));
    }

    @Test public void coreBookkeepingActivitiesRemainRegistered() throws Exception {
        Application application=ApplicationProvider.getApplicationContext();
        android.content.pm.PackageInfo info=application.getPackageManager().getPackageInfo(application.getPackageName(),android.content.pm.PackageManager.GET_ACTIVITIES);
        java.util.Set<String> names=new java.util.HashSet<>();
        for(android.content.pm.ActivityInfo activity:info.activities)names.add(activity.name);
        for(String name:new String[]{"account.AccountEditActivity","account.AccountListActivity","book.BookManageActivity","detail.DetailRefundActivity","chart.ChartListActivity","setting.backup.BackupActivity","setting.export.ExportImportHomeActivity","about.FreeEditionActivity"}) {
            Assert.assertTrue("Missing activity: "+name,names.contains("com.ledger.jz."+name));
        }
    }

    @Test public void extractedDatabaseCopyPreservesBackupBytes() throws Exception {
        File database=new File(BaseApplication.f1092a.getFilesDir(),"objectbox/objectbox/data.mdb");
        Assert.assertTrue(database.getParentFile().mkdirs()||database.getParentFile().isDirectory());
        byte[] fixture=new byte[]{3,17,0,42,99};
        Files.write(database.toPath(),fixture);
        File target=new File(BaseApplication.f1092a.getFilesDir(),"backup-copy-test.mdb");
        boolean[] copied=new boolean[]{false};long[] duration=new long[]{-1};
        new BackupDatabaseCopy(target,copied,duration).run();
        Assert.assertTrue(copied[0]);
        Assert.assertArrayEquals(fixture,Files.readAllBytes(target.toPath()));
        Assert.assertTrue(duration[0]>=0);
        Files.deleteIfExists(database.toPath());Files.deleteIfExists(target.toPath());
    }
}
