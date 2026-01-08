package com.oplus.gallery.standard_lib.codec.drawable;

import androidx.exifinterface.media.ExifInterface;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DataStreamExt.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001H\n¢\u0006\u0002\b\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "invoke", "com/oplus/gallery/standard_lib/codec/utils/DataStreamExtKt$writeAny$1"}, k = 3, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDataStreamExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataStreamExt.kt\ncom/oplus/gallery/standard_lib/codec/utils/DataStreamExtKt$writeAny$1\n*L\n1#1,154:1\n*E\n"})
/* loaded from: classes10.dex */
public final class BasicOLiveImageContent$serialize$$inlined$writeAny$4 extends Lambda implements Function0<String> {
    public static final BasicOLiveImageContent$serialize$$inlined$writeAny$4 INSTANCE = new BasicOLiveImageContent$serialize$$inlined$writeAny$4();

    public BasicOLiveImageContent$serialize$$inlined$writeAny$4() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[writeAny] unsupported type: " + Reflection.nullableTypeOf(AVPlayer.d.class);
    }
}
