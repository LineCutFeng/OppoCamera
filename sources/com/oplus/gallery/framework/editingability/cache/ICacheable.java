package com.oplus.gallery.framework.editingability.cache;

import java.io.Serializable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;

/* compiled from: Content.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b`\u0018\u00002\u00020\u00012\u00020\u0002J\b\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\bH&J\b\u0010\n\u001a\u00020\u0006H&J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH&J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH&R\u0014\u0010\u0011\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0013R\u0014\u0010\u001c\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/oplus/gallery/framework/editingability/cache/ICacheable;", "Ljava/io/Serializable;", "", "", "getContentSize", "supportType", "", "supportCache", "", "recycle", "isRecycle", "", "filePath", "saveContentToFile", "loadContentFromFile", "getKey", "()Ljava/lang/String;", "key", "getSupportCache", "()I", "getWidth", "width", "getHeight", "height", "getSize", "size", "getNeedForceUpdate", "()Z", "needForceUpdate", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public interface ICacheable extends Serializable {
    @Override // com.oplus.gallery.framework.editingability.cache.IContent
    /* synthetic */ ReentrantLock getContentLock();

    @Override // com.oplus.gallery.framework.editingability.cache.IContent
    int getContentSize();

    int getHeight();

    String getKey();

    boolean getNeedForceUpdate();

    int getSize();

    int getSupportCache();

    int getWidth();

    boolean isRecycle();

    boolean loadContentFromFile(String str);

    void recycle();

    boolean saveContentToFile(String str);

    boolean supportCache(int i);
}
