package com.oplus.gallery.framework.editingability.cache;

import com.oplus.aiunit.vision.gg8;
import com.oplus.aiunit.vision.hb5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Content.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\n\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\u0003XD¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/oplus/gallery/framework/editingability/cache/ByteArrayContent;", "Lcom/oplus/gallery/framework/editingability/cache/BaseContent;", "key", "", "supportCache", "", "byteArray", "", "(Ljava/lang/String;I[B)V", TriggerEvent.NOTIFICATION_TAG, "getTag", "()Ljava/lang/String;", "getByteArray", "getContentSize", "isRecycle", "", "loadContentFromFile", "filePath", "recycle", "", "saveContentToFile", "toString", "editingability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Content.kt\ncom/oplus/gallery/framework/editingability/cache/ByteArrayContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1#2:346\n*E\n"})
/* loaded from: classes9.dex */
public final class ByteArrayContent extends BaseContent {
    private byte[] byteArray;
    private final String tag = "Cache#ByteArrayContent";

    /* compiled from: Content.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("[loadContentFromFile], error = "));
        }
    }

    /* compiled from: Content.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("[loadContentFromFile], cost time="));
        }
    }

    /* compiled from: Content.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$it, new StringBuilder("[saveContentToFile], error = "));
        }
    }

    /* compiled from: Content.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j) {
            super(0);
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return gg8.a(System.currentTimeMillis(), this.$startTime, new StringBuilder("[saveContentToFile], cost time="));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ByteArrayContent(String str, int i, byte[] bArr) {
        super(str, i, 0, 0, 0);
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        this.byteArray = bArr;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.BaseContent, com.oplus.gallery.framework.editingability.cache.IContent
    public byte[] getByteArray() {
        return this.byteArray;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable, com.oplus.gallery.framework.editingability.cache.IContent
    public int getContentSize() {
        byte[] bArr = this.byteArray;
        if (bArr != null) {
            return bArr.length;
        }
        return 0;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.BaseContent
    public String getTag() {
        return this.tag;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable
    public boolean isRecycle() {
        if (this.byteArray == null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.BaseContent, com.oplus.gallery.framework.editingability.cache.ICacheable
    public boolean loadContentFromFile(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "filePath");
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            FileInputStream fileInputStream = new FileInputStream(new File(str));
            byte[] readBytes = ByteStreamsKt.readBytes(fileInputStream);
            CloseableKt.closeFinally(fileInputStream, null);
            this.byteArray = readBytes;
            obj = Result.m99constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.s(getTag(), 3, null, new a(r3), 4);
            obj = Boolean.FALSE;
        }
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        kg8.c(getTag(), 3, new b(currentTimeMillis));
        return bool.booleanValue();
    }

    @Override // com.oplus.gallery.framework.editingability.cache.ICacheable
    public void recycle() {
        this.byteArray = null;
    }

    @Override // com.oplus.gallery.framework.editingability.cache.BaseContent, com.oplus.gallery.framework.editingability.cache.ICacheable
    public boolean saveContentToFile(String str) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "filePath");
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.Companion;
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
            fileOutputStream.write(this.byteArray);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, null);
            obj = Result.m99constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.s(getTag(), 3, null, new c(r3), 4);
            obj = Boolean.FALSE;
        }
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        kg8.c(getTag(), 3, new d(currentTimeMillis));
        return bool.booleanValue();
    }

    @Override // java.lang.Object
    public String toString() {
        return "ByteArrayContent(hashCode=" + hashCode() + ", key=" + getKey() + ", supportCache=" + getSupportCache() + ", byteArray=" + this.byteArray + ')';
    }
}
