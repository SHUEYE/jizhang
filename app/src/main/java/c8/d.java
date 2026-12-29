package c8;

import a2.j;
import android.content.res.AssetFileDescriptor;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ledger.jz.entity.AccountBalanceEditEntityCursor;
import com.ledger.jz.entity.AccountBookEntityCursor;
import com.ledger.jz.entity.AccountGroupEntityCursor;
import com.ledger.jz.entity.AutoAccountMapEntityCursor;
import com.ledger.jz.entity.AutoDraftEntityCursor;
import com.ledger.jz.entity.AutoRemarkMapEntityCursor;
import com.ledger.jz.entity.AutoTagMapEntityCursor;
import com.ledger.jz.entity.BudgetEntityCursor;
import com.ledger.jz.entity.BudgetItemEntityCursor;
import com.ledger.jz.entity.CommonFilterEntityCursor;
import com.ledger.jz.entity.ConfigEntityCursor;
import com.ledger.jz.entity.CurrencyEntityCursor;
import com.ledger.jz.entity.DbFixEntityCursor;
import com.ledger.jz.entity.DetailEntity;
import com.ledger.jz.entity.DetailLinkEntityCursor;
import com.ledger.jz.entity.HookEntityCursor;
import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements io.objectbox.query.QueryFilter, l8.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile d f359b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f360a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [a8.d.a(long):void, com.ledger.jz.core.db.h.f():void, com.bumptech.glide.b.c(android.content.Context, com.bumptech.glide.GeneratedAppGlideModule):void, com.bumptech.glide.load.engine.w.<clinit>():void, com.ledger.jz.entity.AccountBookEntity_.<clinit>():void, com.ledger.jz.entity.AutoAccountMapEntity_.<clinit>():void, com.ledger.jz.entity.AutoTagMapEntity_.<clinit>():void, com.ledger.jz.entity.BudgetEntity_.<clinit>():void, com.ledger.jz.entity.BudgetItemEntity_.<clinit>():void, com.ledger.jz.entity.ConfigEntity_.<clinit>():void, com.ledger.jz.entity.CurrencyEntity_.<clinit>():void, com.ledger.jz.entity.DbFixEntity_.<clinit>():void, com.ledger.jz.entity.DetailLinkEntity_.<clinit>():void, kotlin.text.m.k():void, s5.a.f(com.bumptech.glide.b, java.util.List, t0.a):com.bumptech.glide.h] */
    public /* synthetic */ d(int i10) {
        this.f360a = i10;
    }

    public d(j7.d dVar, FragmentManager fragmentManager) {
        this.f360a = 13;
    }
    public void a(FragmentActivity fragmentActivity) {
    }
    @Override
    public boolean keep(Object obj) {
        return b(obj);
    }
    public boolean b(Object obj) {
        switch (this.f360a) {
            case 2:
                DetailEntity detailEntity = (DetailEntity) obj;
                return (detailEntity.currency == detailEntity.baseCurrency && com.ledger.jz.core.util.d.z(detailEntity.currencyAmount, detailEntity.baseCurrencyAmount)) || (com.ledger.jz.setting.currency.c.i(detailEntity.baseCurrency) && com.ledger.jz.core.util.d.z(detailEntity.amount, detailEntity.baseCurrencyAmount));
            default:
                DetailEntity detailEntity2 = (DetailEntity) obj;
                return (detailEntity2.itemType.getTarget() == null || detailEntity2.type.getTargetId() == detailEntity2.itemType.getTarget().type.getTargetId()) ? false : true;
        }
    }
    public Object c() {
        return null;
    }
    public Cursor i(Transaction transaction, long j3, BoxStore boxStore) {
        switch (this.f360a) {
            case 15:
                return new AccountBalanceEditEntityCursor(transaction, j3, boxStore);
            case 16:
                return new AccountBookEntityCursor(transaction, j3, boxStore);
            case 17:
                return new AccountGroupEntityCursor(transaction, j3, boxStore);
            case 18:
                return new AutoAccountMapEntityCursor(transaction, j3, boxStore);
            case 19:
                return new AutoDraftEntityCursor(transaction, j3, boxStore);
            case 20:
                return new AutoRemarkMapEntityCursor(transaction, j3, boxStore);
            case 21:
                return new AutoTagMapEntityCursor(transaction, j3, boxStore);
            case 22:
                return new BudgetEntityCursor(transaction, j3, boxStore);
            case 23:
                return new BudgetItemEntityCursor(transaction, j3, boxStore);
            case 24:
                return new CommonFilterEntityCursor(transaction, j3, boxStore);
            case 25:
                return new ConfigEntityCursor(transaction, j3, boxStore);
            case 26:
                return new CurrencyEntityCursor(transaction, j3, boxStore);
            case 27:
                return new DbFixEntityCursor(transaction, j3, boxStore);
            case 28:
                return new DetailLinkEntityCursor(transaction, j3, boxStore);
            default:
                return new HookEntityCursor(transaction, j3, boxStore);
        }
    }
    public void j(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }
    public void l(MediaExtractor mediaExtractor, Object obj) throws IOException {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }
}
