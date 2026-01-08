package com.oplus.supertext.core.data;

import android.graphics.drawable.Drawable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MapAppEntity.kt */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/oplus/supertext/core/data/MapAppEntity;", "", "name", "", "icon", "Landroid/graphics/drawable/Drawable;", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;)V", "getIcon", "()Landroid/graphics/drawable/Drawable;", "getName", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ostatic_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MapAppEntity {
    private final Drawable icon;
    private final String name;

    public MapAppEntity(String str, Drawable drawable) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.name = str;
        this.icon = drawable;
    }

    public static /* synthetic */ MapAppEntity copy$default(MapAppEntity mapAppEntity, String str, Drawable drawable, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mapAppEntity.name;
        }
        if ((i & 2) != 0) {
            drawable = mapAppEntity.icon;
        }
        return mapAppEntity.copy(str, drawable);
    }

    public final String component1() {
        return this.name;
    }

    public final Drawable component2() {
        return this.icon;
    }

    public final MapAppEntity copy(String str, Drawable drawable) {
        Intrinsics.checkNotNullParameter(str, "name");
        return new MapAppEntity(str, drawable);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MapAppEntity)) {
            return false;
        }
        MapAppEntity mapAppEntity = (MapAppEntity) obj;
        if (Intrinsics.areEqual(this.name, mapAppEntity.name) && Intrinsics.areEqual(this.icon, mapAppEntity.icon)) {
            return true;
        }
        return false;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int i;
        int hashCode = this.name.hashCode() * 31;
        Drawable drawable = this.icon;
        if (drawable == null) {
            i = 0;
        } else {
            i = drawable.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "MapAppEntity(name=" + this.name + ", icon=" + this.icon + ')';
    }
}
