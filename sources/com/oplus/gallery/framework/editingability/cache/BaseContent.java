package com.oplus.gallery.framework.editingability.cache;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.f96;
import com.oplus.aiunit.vision.kg8;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: Content.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\b \u0018\u00002\u00020\u00012\u00020\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nJ\n\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0004H\u0016J\u0010\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0006H\u0016R\u0014\u0010\b\u001a\u00020\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010XD¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\t\u001a\u00020\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\fR\u0012\u0010\u0015\u001a\u00020\u0004X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u0014\u0010\u0007\u001a\u00020\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\f¨\u0006 "}, d2 = {"Lcom/oplus/gallery/framework/editingability/cache/BaseContent;", "Lcom/oplus/gallery/framework/editingability/cache/ICacheable;", "Lcom/oplus/gallery/framework/editingability/cache/IContent;", "key", "", "supportCache", "", "width", "height", "size", "(Ljava/lang/String;IIII)V", "getHeight", "()I", "getKey", "()Ljava/lang/String;", "needForceUpdate", "", "getNeedForceUpdate", "()Z", "getSize", "getSupportCache", TriggerEvent.NOTIFICATION_TAG, "getTag", "getWidth", "getBitmap", "Landroid/graphics/Bitmap;", "getByteArray", "", "loadContentFromFile", "filePath", "saveContentToFile", "supportType", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public abstract class BaseContent implements ICacheable, IContent {
    private final int height;
    private final String key;
    private final boolean needForceUpdate;
    private final int size;
    private final int supportCache;
    private final int width;

    /* compiled from: Content.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ int $supportType;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.$supportType = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "supportCache, not support cache type: " + this.$supportType;
        }
    }

    public BaseContent(String str, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(str, "key");
        this.key = str;
        this.supportCache = i;
        this.width = i2;
        this.height = i3;
        this.size = i4;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.IContent
    public Bitmap getBitmap() {
        return null;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.IContent
    public byte[] getByteArray() {
        return null;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable, com.oplus.gallery.framework.editingability.cache.IContent
    public ReentrantLock getContentLock() {
        return null;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable
    public int getHeight() {
        return this.height;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable
    public String getKey() {
        return this.key;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable
    public boolean getNeedForceUpdate() {
        return this.needForceUpdate;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable
    public int getSize() {
        return this.size;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable
    public int getSupportCache() {
        return this.supportCache;
    }

    public abstract String getTag();

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable
    public int getWidth() {
        return this.width;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable
    public boolean loadContentFromFile(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        return true;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable
    public boolean saveContentToFile(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        return true;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable
    public boolean supportCache(int i) {
        if ((getSupportCache() & i) != 0) {
            return true;
        }
        f96.a(kg8.f6299a, getTag(), new a(i));
        return false;
    }
}
