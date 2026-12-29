package com.ledger.jz.entity;

import android.content.Context;
import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToOne;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Entity
public class TagEntity extends com.ledger.jz.setting.base.h implements Cloneable {
    transient BoxStore __boxStore;
    public long bookId;
    public int color;
    public ToOne<TagGroupEntity> group;
    public long id;
    public boolean isDelete;
    public boolean isMark;
    public long markOrder;
    public String name;
    public long order;

    public TagEntity() {
        this.group = new ToOne<>(this, TagEntity_.group);
        this.isDelete = false;
    }

    public TagEntity(String str, long j3, int i10, long j4) {
        ToOne<TagGroupEntity> toOne = new ToOne<>(this, TagEntity_.group);
        this.group = toOne;
        this.isDelete = false;
        this.name = str;
        this.bookId = j3;
        this.color = i10;
        if (j4 >= 0) {
            toOne.setTargetId(j4);
        }
    }

    public static int g(Context context, int i10) {
        switch (i10) {
            case 0:
            case 1:
                return 0xFFE57373;
            case 2:
                return 0xFFFFB74D;
            case 3:
                return 0xFFFFF176;
            case 4:
                return 0xFF81C784;
            case 5:
                return 0xFF4DD0E1;
            case 6:
                return 0xFF64B5F6;
            case 7:
                return 0xFFBA68C8;
            case 8:
                return 0xFFA1887F;
            default:
                return i10;
        }
    }

    public static String h(Context context, List list) {
        if (k0.a.B(list)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            TagEntity tagEntity = (TagEntity) list.get(i10);
            sb.append("<font color='");
            sb.append(com.ledger.jz.core.util.c.c(g(context, tagEntity.color)));
            sb.append("'>#");
            sb.append(tagEntity.name);
            if (i10 < size - 1) {
                sb.append(" ");
            }
            sb.append("</font>");
        }
        return sb.toString();
    }

    public static String i(List list) {
        if (k0.a.B(list)) {
            return "";
        }
        StringBuilder sb = new StringBuilder(((TagEntity) list.get(0)).name);
        for (int i10 = 1; i10 < list.size(); i10++) {
            sb.append("，");
            sb.append(((TagEntity) list.get(i10)).name);
        }
        return sb.toString();
    }

    public static String j(List list) {
        if (k0.a.B(list)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb.append("#");
            sb.append(((TagEntity) list.get(i10)).name);
            sb.append(" ");
        }
        return sb.toString();
    }
    public final long a() {
        return this.id;
    }
    public final String b() {
        return this.name;
    }
    public final long c() {
        if (this.order == 0) {
            this.order = this.id;
        }
        return this.order;
    }
    public final void d() {
        this.isDelete = true;
    }
    public final void e(long j3) {
        this.order = j3;
    }

    /* JADX DEBUG: Method merged with bridge method: clone()Ljava/lang/Object; */
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final TagEntity clone() {
        TagEntity tagEntity = new TagEntity();
        tagEntity.name = this.name;
        tagEntity.isDelete = this.isDelete;
        tagEntity.order = this.order;
        tagEntity.bookId = this.bookId;
        tagEntity.color = this.color;
        tagEntity.isMark = this.isMark;
        tagEntity.markOrder = this.markOrder;
        ToOne<TagGroupEntity> toOne = this.group;
        if (toOne != null) {
            tagEntity.group.setTarget(toOne.getTarget());
        }
        return tagEntity;
    }
}
