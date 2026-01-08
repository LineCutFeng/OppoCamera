package com.oplus.gallery.framework.editingability.cache;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Content.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0005H\u0016J\b\u0010\u001d\u001a\u00020\u000fH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u0003H\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u000fXD¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u0003XD¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006!"}, d2 = {"Lcom/oplus/gallery/framework/editingability/cache/TextureContent;", "Lcom/oplus/gallery/framework/editingability/cache/BaseContent;", "key", "", "supportCache", "", "width", "height", "textureId", "colorSpace", "Landroid/graphics/ColorSpace;", "(Ljava/lang/String;IIIILandroid/graphics/ColorSpace;)V", "getColorSpace", "()Landroid/graphics/ColorSpace;", "isInUse", "", "()Z", "setInUse", "(Z)V", "needForceUpdate", "getNeedForceUpdate", TriggerEvent.NOTIFICATION_TAG, "getTag", "()Ljava/lang/String;", "getTextureId", "()I", "getBitmap", "Landroid/graphics/Bitmap;", "getContentSize", "isRecycle", "recycle", "", "toString", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class TextureContent extends BaseContent {
    private final ColorSpace colorSpace;
    private boolean isInUse;
    private final int textureId;
    private final String tag = "Cache#TextureContent";
    private final boolean needForceUpdate = true;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TextureContent(String str, int i, int i2, int i3, int i4, ColorSpace colorSpace) {
        super(str, i, i2, i3, i2 * i3);
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        this.textureId = i4;
        this.colorSpace = colorSpace;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.BaseContent, com.oplus.gallery.framework.editingability.cache.IContent
    public Bitmap getBitmap() {
        return null;
    }

    public final ColorSpace getColorSpace() {
        return this.colorSpace;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable, com.oplus.gallery.framework.editingability.cache.IContent
    public int getContentSize() {
        return getSize();
    }

    @Override // com.oplus.gallery.framework.editingability.cache.BaseContent, com.oplus.gallery.framework.editingability.cache.ICacheable
    public boolean getNeedForceUpdate() {
        return this.needForceUpdate;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.BaseContent
    public String getTag() {
        return this.tag;
    }

    public final int getTextureId() {
        return this.textureId;
    }

    public final boolean isInUse() {
        return this.isInUse;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable
    public boolean isRecycle() {
        if (this.textureId <= 0) {
            return true;
        }
        return false;
    }

    public final void setInUse(boolean z) {
        this.isInUse = z;
    }

    @Override // java.lang.Object
    public String toString() {
        return "TextureContent(hashCode=" + hashCode() + ", key=" + getKey() + ", supportCache=" + getSupportCache() + ", textureId=" + this.textureId + ", size=" + getSize() + ')';
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable
    public void recycle() {
    }
}
