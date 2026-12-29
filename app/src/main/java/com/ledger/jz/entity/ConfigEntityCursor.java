package com.ledger.jz.entity;

import io.objectbox.BoxStore;
import io.objectbox.Cursor;
import io.objectbox.Transaction;
import io.objectbox.relation.ToOne;

/* JADX INFO: loaded from: classes3.dex */
public final class ConfigEntityCursor extends Cursor<ConfigEntity> {
    public final DetailRestartClearConfigConvert g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HomeOrderConvert f1808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HomeOrderConvert f1809i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DetailActionConvert f1810j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final v f1793k = ConfigEntity_.__ID_GETTER;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f1794l = ConfigEntity_.firstStart.id;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f1795m = ConfigEntity_.voiceMapData.id;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f1796n = ConfigEntity_.monthStart.id;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f1797o = ConfigEntity_.weekStart.id;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f1798p = ConfigEntity_.accountSort.id;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f1799q = ConfigEntity_.currency.id;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f1800r = ConfigEntity_.ic.id;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f1801s = ConfigEntity_.headUrl.id;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f1802t = ConfigEntity_.rc.id;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f1803u = ConfigEntity_.pc.id;
    public static final int v = ConfigEntity_.bc.id;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f1804w = ConfigEntity_.cc.id;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f1805x = ConfigEntity_.irc.id;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f1806y = ConfigEntity_.imc.id;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f1807z = ConfigEntity_.bdc.id;
    public static final int A = ConfigEntity_.sxc.id;
    public static final int B = ConfigEntity_.usc.id;
    public static final int C = ConfigEntity_.cdc.id;
    public static final int D = ConfigEntity_.hideBudget.id;
    public static final int E = ConfigEntity_.hideBudgetItem.id;
    public static final int F = ConfigEntity_.hideQuickEntry.id;
    public static final int G = ConfigEntity_.smsFilter.id;
    public static final int H = ConfigEntity_.bxNotInclude.id;
    public static final int I = ConfigEntity_.bxNotShow.id;
    public static final int J = ConfigEntity_.showPraise.id;
    public static final int K = ConfigEntity_.accountStyle.id;
    public static final int L = ConfigEntity_.notAutoBackupManage.id;
    public static final int M = ConfigEntity_.homeRefresh.id;
    public static final int N = ConfigEntity_.detailRestart.id;
    public static final int O = ConfigEntity_.homeOrder.id;
    public static final int P = ConfigEntity_.chartOrder.id;
    public static final int Q = ConfigEntity_.detailAction.id;
    public static final int R = ConfigEntity_.defaultBookId.id;
    public static final int S = ConfigEntity_.defaultAccountId.id;

    public ConfigEntityCursor(Transaction transaction, long j3, BoxStore boxStore) {
        super(transaction, j3, ConfigEntity_.__INSTANCE, boxStore);
        this.g = new DetailRestartClearConfigConvert();
        this.f1808h = new HomeOrderConvert();
        this.f1809i = new HomeOrderConvert();
        this.f1810j = new DetailActionConvert();
    }
    public final long getId(ConfigEntity obj) {
        f1793k.getClass();
        return ((ConfigEntity) obj).id;
    }
    public final long put(ConfigEntity obj) {
        ConfigEntity configEntity = (ConfigEntity) obj;
        ToOne<AccountBookEntity> toOne = configEntity.defaultBook;
        if (toOne != null && toOne.internalRequiresPutTarget()) {
            Cursor<AccountBookEntity> cursorD = getRelationTargetCursor(AccountBookEntity.class);
            try {
                toOne.internalPutTarget(cursorD);
                cursorD.close();
            } catch (Throwable th) {
                cursorD.close();
                throw th;
            }
        }
        ToOne<AccountEntity> toOne2 = configEntity.defaultAccount;
        if (toOne2 != null && toOne2.internalRequiresPutTarget()) {
            Cursor<AccountEntity> cursorD2 = getRelationTargetCursor(AccountEntity.class);
            try {
                toOne2.internalPutTarget(cursorD2);
                cursorD2.close();
            } catch (Throwable th2) {
                cursorD2.close();
                throw th2;
            }
        }
        String str = configEntity.voiceMapData;
        int i10 = str != null ? f1795m : 0;
        String str2 = configEntity.headUrl;
        int i11 = str2 != null ? f1801s : 0;
        String str3 = configEntity.smsFilter;
        int i12 = str3 != null ? G : 0;
        DetailRestartClearConfig detailRestartClearConfig = configEntity.detailRestart;
        int i13 = detailRestartClearConfig != null ? N : 0;
        Cursor.collect400000(this.cursor, 0L, 1, i10, str, i11, str2, i12, str3, i13, i13 != 0 ? this.g.convertToDatabaseValue(detailRestartClearConfig) : null);
        HomeOrderConfig homeOrderConfig = configEntity.homeOrder;
        int i14 = homeOrderConfig != null ? O : 0;
        HomeOrderConfig homeOrderConfig2 = configEntity.chartOrder;
        int i15 = homeOrderConfig2 != null ? P : 0;
        DetailActionConfig detailActionConfig = configEntity.detailAction;
        int i16 = detailActionConfig != null ? Q : 0;
        Cursor.collect313311(this.cursor, 0L, 0, i14, i14 != 0 ? this.f1808h.convertToDatabaseValue(homeOrderConfig) : null, i15, i15 != 0 ? this.f1809i.convertToDatabaseValue(homeOrderConfig2) : null, i16, i16 != 0 ? this.f1810j.convertToDatabaseValue(detailActionConfig) : null, 0, null, f1794l, configEntity.firstStart, R, configEntity.defaultBook.getTargetId(), S, configEntity.defaultAccount.getTargetId(), f1796n, configEntity.monthStart, f1797o, configEntity.weekStart, f1798p, configEntity.accountSort, 0, 0.0f, 0, 0.0d);
        Cursor.collect313311(this.cursor, 0L, 0, 0, null, 0, null, 0, null, 0, null, f1799q, configEntity.currency, f1800r, configEntity.ic, f1802t, configEntity.rc, f1803u, configEntity.pc, v, configEntity.bc, f1804w, configEntity.cc, 0, 0.0f, 0, 0.0d);
        Cursor.collect313311(this.cursor, 0L, 0, 0, null, 0, null, 0, null, 0, null, f1805x, configEntity.irc, f1806y, configEntity.imc, f1807z, configEntity.bdc, A, configEntity.sxc, B, configEntity.usc, C, configEntity.cdc, 0, 0.0f, 0, 0.0d);
        Integer num = configEntity.homeRefresh;
        int i17 = num != null ? M : 0;
        Cursor.collect313311(this.cursor, 0L, 0, 0, null, 0, null, 0, null, 0, null, K, configEntity.accountStyle, i17, i17 != 0 ? num.intValue() : 0L, D, configEntity.hideBudget ? 1L : 0L, E, configEntity.hideBudgetItem ? 1 : 0, F, configEntity.hideQuickEntry ? 1 : 0, H, configEntity.bxNotInclude ? 1 : 0, 0, 0.0f, 0, 0.0d);
        long jCollect004000 = Cursor.collect004000(this.cursor, configEntity.id, 2, I, configEntity.bxNotShow ? 1L : 0L, J, configEntity.showPraise ? 1L : 0L, L, configEntity.notAutoBackupManage ? 1L : 0L, 0, 0L);
        configEntity.id = jCollect004000;
        configEntity.__boxStore = this.boxStoreForEntities;
        return jCollect004000;
    }
}
