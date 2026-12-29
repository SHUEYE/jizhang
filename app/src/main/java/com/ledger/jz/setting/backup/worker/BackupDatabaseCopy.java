package com.ledger.jz.setting.backup.worker;
import com.ledger.base.activity.BaseApplication;
import java.io.File;
/** Copies the database during the existing backup transaction. */
public final class BackupDatabaseCopy implements Runnable {
    private final File destination; private final boolean[] result; private final long[] duration;
    public BackupDatabaseCopy(File destination, boolean[] result, long[] duration) {
        this.destination=destination;this.result=result;this.duration=duration;
    }
    @Override public void run() {
        long started=System.currentTimeMillis();boolean copied=true;
        try { t2.a.b(new File(BaseApplication.f1092a.getFilesDir()+"/objectbox/objectbox/data.mdb"),destination,false); }
        catch(Exception error) { kotlin.reflect.w.H(error);copied=false; }
        result[0]=copied;duration[0]=System.currentTimeMillis()-started;
    }
}
