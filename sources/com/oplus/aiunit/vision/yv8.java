package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.wmc;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import com.oplus.gallery.foundation.database.album.entry.CoverItem;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumModel.kt */
/* loaded from: classes9.dex */
public class yv8<T extends wmc> extends a<qlc> implements qs4 {

    /* renamed from: a  reason: collision with root package name */
    public T f12730a;
    public final fue b;

    public yv8() {
        super(null, 1, null);
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void clearDirty() {
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            mediaSet.l();
        }
    }

    public final fue e() {
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            return mediaSet.b;
        }
        return null;
    }

    public final void f(fue fue) {
        T t;
        Intrinsics.checkNotNullParameter(fue, "albumPath");
        MediaObject g = j45.g(fue);
        if (g instanceof wmc) {
            t = (T) ((wmc) g);
        } else {
            t = null;
        }
        if (!Intrinsics.areEqual(getMediaSet(), t)) {
            T mediaSet = getMediaSet();
            if (mediaSet != null) {
                mediaSet.m(t);
            }
            this.f12730a = t;
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void forceDirty() {
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            mediaSet.n();
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public List<fue> getAllPath() {
        List<fue> list;
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            list = mediaSet.o();
        } else {
            list = null;
        }
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public int getCount() {
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            return mediaSet.q();
        }
        return -1;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final List<qlc> getCoverItems() {
        List<qlc> list;
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            list = mediaSet.s();
        } else {
            list = null;
        }
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final String getDirName() {
        String str;
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            str = mediaSet.v();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public int getIndexOfItem(fue fue, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(fue, "path");
        if ((getMediaSet() instanceof r) || (getMediaSet() instanceof sl7)) {
            z = true;
        } else {
            z = false;
        }
        if (z || ((getMediaSet() instanceof abm) && !(getMediaSet() instanceof bt1))) {
            T mediaSet = getMediaSet();
            if (mediaSet != null) {
                return mediaSet.z(i, fue);
            }
            return -1;
        }
        T mediaSet2 = getMediaSet();
        if (mediaSet2 != null) {
            return mediaSet2.x(fue, i);
        }
        return -1;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public int getIndexOfItemOffset(int i, fue fue, int i2) {
        T mediaSet = getMediaSet();
        if (mediaSet == null) {
            return -1;
        }
        int max = Math.max(0, i - i2);
        int w = wmc.w(fue, mediaSet.M(max, (i + i2) - max));
        if (w != -1) {
            return max + w;
        }
        return -1;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public List<qlc> getItems(int i, int i2) {
        List<qlc> list;
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            list = mediaSet.M(i, i2);
        } else {
            list = null;
        }
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    public final T getMediaSet() {
        fue fue;
        T t;
        if (this.f12730a == null && (fue = this.b) != null) {
            MediaObject g = j45.g(fue);
            if (g instanceof wmc) {
                t = (T) ((wmc) g);
            } else {
                t = null;
            }
            this.f12730a = t;
        }
        return this.f12730a;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final String getName() {
        String str;
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            str = mediaSet.E();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public wmc getPackedMediaSet() {
        return getMediaSet();
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final List<fue> getPaths(int i, int i2) {
        List<fue> list;
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            list = mediaSet.I(i, i2);
        } else {
            list = null;
        }
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        return list;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public Bundle getSpecifiedCount() {
        Bundle bundle;
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("key_require_specified_count", 7);
            bundle = mediaSet.L(bundle2);
        } else {
            bundle = null;
        }
        if (bundle == null) {
            return new Bundle();
        }
        return bundle;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final boolean refreshCover(boolean z) {
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            return mediaSet.X(z);
        }
        return false;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void registerContentChangedListener(o9e o9e) {
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.registerContentChangedListener(o9e);
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            mediaSet.Y(this);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final long reload() {
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            return mediaSet.a0();
        }
        return -1;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final boolean setCoverItems(List<CoverItem> list) {
        Intrinsics.checkNotNullParameter(list, "covers");
        T mediaSet = getMediaSet();
        if (mediaSet != null) {
            return mediaSet.b0(list);
        }
        return false;
    }

    public void setOrderInternal(boolean z) {
        shc shc;
        T mediaSet = getMediaSet();
        if (mediaSet instanceof shc) {
            shc = (shc) mediaSet;
        } else {
            shc = null;
        }
        if (shc != null) {
            shc.D0(shc.u(z));
        }
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public void setPositiveOrder(boolean z) {
        setOrderInternal(z);
    }

    public final String toString() {
        return super.toString() + "(mediaSet=" + getMediaSet() + ')';
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void unregisterContentChangedListener(o9e o9e) {
        T mediaSet;
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.unregisterContentChangedListener(o9e);
        if (isEmptyListeners() && (mediaSet = getMediaSet()) != null) {
            mediaSet.g0(this);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yv8(fue fue, String str, boolean z) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "modelType");
        Intrinsics.checkNotNullParameter(fue, "path");
        this.b = fue;
        setOrderInternal(z);
    }
}
