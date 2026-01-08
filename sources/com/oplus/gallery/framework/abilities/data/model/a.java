package com.oplus.gallery.framework.abilities.data.model;

import android.net.Uri;
import android.os.Bundle;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.h3d;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.o9e;
import com.oplus.gallery.foundation.database.album.entry.CoverItem;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: BaseModel.kt */
/* loaded from: classes9.dex */
public class a<Data> implements CoroutineScope {
    public static final int COUNT_UNINITIALIZED = -1;
    public static final C0786a Companion = new C0786a();
    public static final int EMPTY_RELOADINFO_SIZE = 1;
    public static final long INVALID_DATA_VERSION = -1;
    public static final int INVALID_INDEX = -1;
    public static final int NO_ITEM = 0;
    public static final String STR_EMPTY = "";
    private static final String TAG = "BaseModel";
    private final /* synthetic */ h3d $$delegate_0;
    private final Object mListenerLock;
    private final HashMap<o9e, Object> mListeners;
    private final String modelType;
    private boolean needForceRefresh;

    /* compiled from: BaseModel.kt */
    /* renamed from: com.oplus.gallery.framework.abilities.data.model.a$a  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0786a {
    }

    public a() {
        this(null, 1, null);
    }

    public static /* synthetic */ void notifyContentChanged$default(a aVar, Uri uri, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                uri = null;
            }
            aVar.notifyContentChanged(uri);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyContentChanged");
    }

    public void finalize() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    public List<fue> getAllPath() {
        return CollectionsKt.emptyList();
    }

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public int getCount() {
        return -1;
    }

    public List<Data> getCoverItems() {
        return CollectionsKt.emptyList();
    }

    public String getDescription() {
        return "";
    }

    public Bundle getDetails() {
        return new Bundle();
    }

    public String getDirName() {
        return getName();
    }

    public int getIndexOfItem(fue fue, int i) {
        Intrinsics.checkNotNullParameter(fue, "path");
        return -1;
    }

    public int getIndexOfItemOffset(int i, fue fue, int i2) {
        return -1;
    }

    public List<Data> getItems(int i, int i2) {
        return CollectionsKt.emptyList();
    }

    public String getModelType() {
        return this.modelType;
    }

    public String getName() {
        return "";
    }

    public boolean getNeedForceRefresh() {
        return this.needForceRefresh;
    }

    public List<fue> getPaths(int i, int i2) {
        return CollectionsKt.emptyList();
    }

    public Bundle getSpecifiedCount() {
        return new Bundle();
    }

    public final boolean isEmptyListeners() {
        return this.mListeners.isEmpty();
    }

    public boolean isLoading() {
        return false;
    }

    public final void notifyContentChanged(Uri uri) {
        synchronized (this.mListenerLock) {
            for (o9e o9e : this.mListeners.keySet()) {
                o9e.onContentChanged(this, uri);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.qs4
    public void onContentDirty(Uri uri) {
        notifyContentChanged(uri);
    }

    public boolean refreshCover(boolean z) {
        return false;
    }

    public void registerContentChangedListener(o9e o9e) {
        Intrinsics.checkNotNullParameter(o9e, "listener");
        synchronized (this.mListenerLock) {
            if (this.mListeners.containsKey(o9e)) {
                kg8.b(TAG, 3, "registerContentChangedListener, already add this listener");
                return;
            }
            this.mListeners.put(o9e, null);
            Unit unit = Unit.INSTANCE;
        }
    }

    public long reload() {
        return -1;
    }

    public boolean setCoverItems(List<CoverItem> list) {
        Intrinsics.checkNotNullParameter(list, "covers");
        return false;
    }

    public void setNeedForceRefresh(boolean z) {
        this.needForceRefresh = z;
    }

    public void unregisterContentChangedListener(o9e o9e) {
        Intrinsics.checkNotNullParameter(o9e, "listener");
        synchronized (this.mListenerLock) {
            if (!this.mListeners.containsKey(o9e)) {
                kg8.b(TAG, 3, "unregisterContentChangedListener, listener do not exist");
            } else {
                this.mListeners.remove(o9e);
            }
        }
    }

    public a(String str) {
        Intrinsics.checkNotNullParameter(str, "modelType");
        this.modelType = str;
        this.$$delegate_0 = new h3d();
        this.mListenerLock = new Object();
        this.mListeners = new HashMap<>();
    }

    public /* synthetic */ a(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str);
    }

    public void clearDirty() {
    }

    public void forceDirty() {
    }

    public void setPositiveOrder(boolean z) {
    }

    public void prepareCoverItems(int i, int i2) {
    }
}
