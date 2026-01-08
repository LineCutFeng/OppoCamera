package com.oplus.aiunit.vision;

import android.media.MediaFormat;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MediaMetadataImpl.kt */
/* loaded from: classes8.dex */
public final class glc implements qyc {

    /* renamed from: a  reason: collision with root package name */
    public final MediaFormat f4629a;
    public final Lazy b = LazyKt.lazy(new b(this));
    public final Lazy c = LazyKt.lazy(new a(this));

    /* compiled from: MediaMetadataImpl.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Set<String>> {
        final /* synthetic */ glc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(glc glc) {
            super(0);
            this.this$0 = glc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Set<String> invoke() {
            return this.this$0.f4629a.getFeatures();
        }
    }

    /* compiled from: MediaMetadataImpl.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Set<? extends String>> {
        final /* synthetic */ glc this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(glc glc) {
            super(0);
            this.this$0 = glc;
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            Set<String> keys = this.this$0.f4629a.getKeys();
            Intrinsics.checkNotNullExpressionValue(keys, "getKeys(...)");
            Object value = this.this$0.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return SetsKt.plus((Set) keys, (Iterable) ((Set) value));
        }
    }

    public glc(MediaFormat mediaFormat) {
        Intrinsics.checkNotNullParameter(mediaFormat, "data");
        this.f4629a = mediaFormat;
    }

    @Override // com.oplus.aiunit.vision.qyc
    public final Object a(String str) {
        Intrinsics.checkNotNullParameter(str, "key");
        MediaFormat mediaFormat = this.f4629a;
        int valueTypeForKey = mediaFormat.getValueTypeForKey(str);
        if (valueTypeForKey == 1) {
            return Integer.valueOf(mediaFormat.getInteger(str));
        }
        if (valueTypeForKey == 2) {
            return Long.valueOf(mediaFormat.getLong(str));
        }
        if (valueTypeForKey == 3) {
            return Float.valueOf(mediaFormat.getFloat(str));
        }
        if (valueTypeForKey == 4) {
            return mediaFormat.getString(str);
        }
        if (valueTypeForKey == 5) {
            return mediaFormat.getByteBuffer(str);
        }
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!((Set) value).contains(str)) {
            return null;
        }
        return Boolean.valueOf(mediaFormat.getFeatureEnabled(str));
    }

    @Override // com.oplus.aiunit.vision.qyc
    public final Set<String> getKeys() {
        return (Set) this.b.getValue();
    }

    public final String toString() {
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter("MediaFormatMetadata", "host");
        return if3.a("MediaFormatMetadata(", CollectionsKt___CollectionsKt.joinToString$default(getKeys(), null, null, null, 0, null, new pyc(this), 31, null), ")");
    }
}
