package com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur;

import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.mx2;
import com.oplus.aiunit.vision.tb;
import com.oplus.aiunit.vision.zd8;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CameraRearConfig.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u000e\n\u0002\u0010\u0015\n\u0002\b\u0017\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b8\n\u0002\u0010\u000e\n\u0002\bJ\b\b\u0018\u0000 Ê\u00012\u00020\u0001:\u0002Ê\u0001B\u0005\u0012\b\b\u0002\u0010L\u001a\u00020\u000f\u0012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010W\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010X\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010]\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010^\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010_\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010`\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010g\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010h\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010i\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010j\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010k\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010l\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010m\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010o\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010p\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010q\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010r\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010s\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010t\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=\u0012\n\b\u0002\u0010u\u001a\u0004\u0018\u00010%\u0012\u0010\b\u0002\u0010v\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=\u0012\u0010\b\u0002\u0010w\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=\u0012\u0010\b\u0002\u0010x\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=\u0012\n\b\u0002\u0010y\u001a\u0004\u0018\u00010D\u0012\n\b\u0002\u0010z\u001a\u0004\u0018\u00010D\u0012\n\b\u0002\u0010{\u001a\u0004\u0018\u00010D\u0012\n\b\u0002\u0010|\u001a\u0004\u0018\u00010H\u0012\n\b\u0002\u0010}\u001a\u0004\u0018\u00010H\u0012\n\b\u0002\u0010~\u001a\u0004\u0018\u00010H¢\u0006\u0006\bÈ\u0001\u0010É\u0001J\u001a\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\tJ\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u000e\u001a\u00020\u0002H\u0016J\t\u0010\u0010\u001a\u00020\u000fHÆ\u0003J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0016HÆ\u0003J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0012J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0012J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0012J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0012J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0012J\u0012\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0012J\u0012\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0012J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0012J\u000b\u0010&\u001a\u0004\u0018\u00010%HÆ\u0003J\u0012\u0010'\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b'\u0010!J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u0012J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u0012J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u0012J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010\u0012J\u0012\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b,\u0010\u001eJ\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u0012J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010\u0012J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010\u0012J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010\u0012J\u0012\u00101\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b1\u0010\u0012J\u0012\u00102\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b2\u0010\u0012J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010\u0012J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010\u0012J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010\u0012J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010\u0012J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010\u0012J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u0010\u0012J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010\u0012J\u0012\u0010:\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b:\u0010\u001eJ\u0012\u0010;\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b;\u0010\u001eJ\u0012\u0010<\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u0010\u0012J\u0018\u0010>\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=HÆ\u0003¢\u0006\u0004\b>\u0010?J\u000b\u0010@\u001a\u0004\u0018\u00010%HÆ\u0003J\u0018\u0010A\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=HÆ\u0003¢\u0006\u0004\bA\u0010?J\u0018\u0010B\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=HÆ\u0003¢\u0006\u0004\bB\u0010?J\u0018\u0010C\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=HÆ\u0003¢\u0006\u0004\bC\u0010?J\u000b\u0010E\u001a\u0004\u0018\u00010DHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010DHÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010DHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010HHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010HHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010HHÆ\u0003J\u0005\u0010\u001a\u00020\u00002\b\b\u0002\u0010L\u001a\u00020\u000f2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010W\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010]\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010`\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010d\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010g\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010h\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010i\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010j\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010k\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010l\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010m\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010o\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010p\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010q\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010r\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010s\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010t\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=2\n\b\u0002\u0010u\u001a\u0004\u0018\u00010%2\u0010\b\u0002\u0010v\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=2\u0010\b\u0002\u0010w\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=2\u0010\b\u0002\u0010x\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=2\n\b\u0002\u0010y\u001a\u0004\u0018\u00010D2\n\b\u0002\u0010z\u001a\u0004\u0018\u00010D2\n\b\u0002\u0010{\u001a\u0004\u0018\u00010D2\n\b\u0002\u0010|\u001a\u0004\u0018\u00010H2\n\b\u0002\u0010}\u001a\u0004\u0018\u00010H2\n\b\u0002\u0010~\u001a\u0004\u0018\u00010HHÆ\u0001¢\u0006\u0005\b\u0010\u0001J\u000b\u0010\u0001\u001a\u00030\u0001HÖ\u0001R\u001a\u0010L\u001a\u00020\u000f8\u0006¢\u0006\u000f\n\u0005\bL\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u001b\u0010M\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bM\u0010\u0001\u001a\u0005\b\u0001\u0010\u0012R\u001b\u0010N\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bN\u0010\u0001\u001a\u0005\b\u0001\u0010\u0012R\u001b\u0010O\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bO\u0010\u0001\u001a\u0005\b\u0001\u0010\u0012R\u001b\u0010P\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bP\u0010\u0001\u001a\u0005\b\u0001\u0010\u0012R\u001c\u0010Q\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\u000f\n\u0005\bQ\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u001c\u0010R\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\u000f\n\u0005\bR\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u001b\u0010S\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bS\u0010\u0001\u001a\u0005\b\u0001\u0010\u0012R\u001b\u0010T\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bT\u0010\u0001\u001a\u0005\b\u0001\u0010\u0012R\u001b\u0010U\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bU\u0010\u0001\u001a\u0005\b\u0001\u0010\u0012R\u001b\u0010V\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bV\u0010\u0001\u001a\u0005\b\u0001\u0010\u0012R\u001b\u0010W\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u000e\n\u0005\bW\u0010\u0001\u001a\u0005\b\u0001\u0010\u001eR\u001b\u0010X\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bX\u0010\u0001\u001a\u0005\b\u0001\u0010\u0012R\u001a\u0010Y\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\r\n\u0005\bY\u0010\u0001\u001a\u0004\bY\u0010!R\u001b\u0010Z\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bZ\u0010\u0001\u001a\u0005\b\u0001\u0010\u0012R\u001b\u0010[\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b[\u0010\u0001\u001a\u0005\b\u0001\u0010\u0012R\u001b\u0010\\\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\\\u0010\u0001\u001a\u0005\b\u0001\u0010\u0012R\u001c\u0010]\u001a\u0004\u0018\u00010%8\u0006¢\u0006\u000f\n\u0005\b]\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u001b\u0010^\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\u000e\n\u0005\b^\u0010\u0001\u001a\u0005\b\u0001\u0010!R\u001b\u0010_\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b_\u0010\u0001\u001a\u0005\b\u0001\u0010\u0012R\u001b\u0010`\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b`\u0010\u0001\u001a\u0005\b\u0001\u0010\u0012R\u001b\u0010a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\ba\u0010\u0001\u001a\u0005\b \u0001\u0010\u0012R\u001b\u0010b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bb\u0010\u0001\u001a\u0005\b¡\u0001\u0010\u0012R\u001b\u0010c\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u000e\n\u0005\bc\u0010\u0001\u001a\u0005\b¢\u0001\u0010\u001eR\u001b\u0010d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bd\u0010\u0001\u001a\u0005\b£\u0001\u0010\u0012R\u001b\u0010e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\be\u0010\u0001\u001a\u0005\b¤\u0001\u0010\u0012R\u001b\u0010f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bf\u0010\u0001\u001a\u0005\b¥\u0001\u0010\u0012R\u001b\u0010g\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bg\u0010\u0001\u001a\u0005\b¦\u0001\u0010\u0012R\u001b\u0010h\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bh\u0010\u0001\u001a\u0005\b§\u0001\u0010\u0012R\u001b\u0010i\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bi\u0010\u0001\u001a\u0005\b¨\u0001\u0010\u0012R\u001a\u0010j\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0005\bj\u0010\u0001\u001a\u0004\bj\u0010\u0012R\u001a\u0010k\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0005\bk\u0010\u0001\u001a\u0004\bk\u0010\u0012R\u001a\u0010l\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0005\bl\u0010\u0001\u001a\u0004\bl\u0010\u0012R\u001b\u0010m\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bm\u0010\u0001\u001a\u0005\b©\u0001\u0010\u0012R\u001b\u0010n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bn\u0010\u0001\u001a\u0005\bª\u0001\u0010\u0012R\u001b\u0010o\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bo\u0010\u0001\u001a\u0005\b«\u0001\u0010\u0012R\u001b\u0010p\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bp\u0010\u0001\u001a\u0005\b¬\u0001\u0010\u0012R\u001b\u0010q\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u000e\n\u0005\bq\u0010\u0001\u001a\u0005\b­\u0001\u0010\u001eR\u001b\u0010r\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\u000e\n\u0005\br\u0010\u0001\u001a\u0005\b®\u0001\u0010\u001eR\u001b\u0010s\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bs\u0010\u0001\u001a\u0005\b¯\u0001\u0010\u0012R!\u0010t\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=8\u0006¢\u0006\u000e\n\u0005\bt\u0010°\u0001\u001a\u0005\b±\u0001\u0010?R\u001c\u0010u\u001a\u0004\u0018\u00010%8\u0006¢\u0006\u000f\n\u0005\bu\u0010\u0001\u001a\u0006\b²\u0001\u0010\u0001R!\u0010v\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=8\u0006¢\u0006\u000e\n\u0005\bv\u0010°\u0001\u001a\u0005\b³\u0001\u0010?R!\u0010w\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=8\u0006¢\u0006\u000e\n\u0005\bw\u0010°\u0001\u001a\u0005\b´\u0001\u0010?R!\u0010x\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=8\u0006¢\u0006\u000e\n\u0005\bx\u0010°\u0001\u001a\u0005\bµ\u0001\u0010?R)\u0010y\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\by\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001\"\u0006\b¹\u0001\u0010º\u0001R)\u0010z\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bz\u0010¶\u0001\u001a\u0006\b»\u0001\u0010¸\u0001\"\u0006\b¼\u0001\u0010º\u0001R)\u0010{\u001a\u0004\u0018\u00010D8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b{\u0010¶\u0001\u001a\u0006\b½\u0001\u0010¸\u0001\"\u0006\b¾\u0001\u0010º\u0001R)\u0010|\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b|\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001\"\u0006\bÂ\u0001\u0010Ã\u0001R)\u0010}\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b}\u0010¿\u0001\u001a\u0006\bÄ\u0001\u0010Á\u0001\"\u0006\bÅ\u0001\u0010Ã\u0001R)\u0010~\u001a\u0004\u0018\u00010H8\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b~\u0010¿\u0001\u001a\u0006\bÆ\u0001\u0010Á\u0001\"\u0006\bÇ\u0001\u0010Ã\u0001¨\u0006Ë\u0001"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearConfig;", "", "", "inputWidth", "inputHeight", "", "init", "Lcom/oplus/aiunit/vision/mx2;", "createCameraBackBlurParams", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraProcessConfig;", "getProcessConfig", "other", "", "equals", "hashCode", "", "component1", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()Ljava/lang/Float;", "component13", "component14", "()Ljava/lang/Boolean;", "component15", "component16", "component17", "", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "", "component41", "()[[I", "component42", "component43", "component44", "component45", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearData;", "component46", "component47", "component48", "", "component49", "component50", "component51", "version", "depthWidth", "depthHeight", "focusX", "focusY", "blurApertures", "blurValue", "blurStrength", "cameraRoll", "spotlightWidth", "spotlightHeight", "fNumber", "distance", "isTeleMaster", "refIndexEv", "minEV", "sceneMode", "focusRect", "focusRectValid", "mirrorEnable", "refocusMode", "lightSpotStrength", "triggerLightSpotBright", "curveVal", "shineThres", "shineLevel", "spotSharpenAmount", "spotSharpenRadius", "foregroundBlurScale", "masterType", "isBigfaceEnable", "isPetsEnable", "isMultisemsegEnable", "oplusBokehVersion", "iso", "zoomRatio", "focusRoiType", "shutter", "aecLuxIdx", "faceCount", "faces", "faceAngles", "keyPointX", "keyPointY", "keyInter", "origin", "depth", "spotlight", "rearSpotlightData", "rearDepthData", "originData", "copy", "(FLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;[F[FLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;[ILjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;[[I[I[[I[[I[[ILcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearData;Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearData;Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearData;[B[B[B)Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearConfig;", "", "toString", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getVersion", "()F", "Ljava/lang/Integer;", "getDepthWidth", "getDepthHeight", "getFocusX", "getFocusY", "[F", "getBlurApertures", "()[F", "getBlurValue", "getBlurStrength", "getCameraRoll", "getSpotlightWidth", "getSpotlightHeight", "Ljava/lang/Float;", "getFNumber", "getDistance", "Ljava/lang/Boolean;", "getRefIndexEv", "getMinEV", "getSceneMode", "[I", "getFocusRect", "()[I", "getFocusRectValid", "getMirrorEnable", "getRefocusMode", "getLightSpotStrength", "getTriggerLightSpotBright", "getCurveVal", "getShineThres", "getShineLevel", "getSpotSharpenAmount", "getSpotSharpenRadius", "getForegroundBlurScale", "getMasterType", "getOplusBokehVersion", "getIso", "getZoomRatio", "getFocusRoiType", "getShutter", "getAecLuxIdx", "getFaceCount", "[[I", "getFaces", "getFaceAngles", "getKeyPointX", "getKeyPointY", "getKeyInter", "Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearData;", "getOrigin", "()Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearData;", "setOrigin", "(Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearData;)V", "getDepth", "setDepth", "getSpotlight", "setSpotlight", "[B", "getRearSpotlightData", "()[B", "setRearSpotlightData", "([B)V", "getRearDepthData", "setRearDepthData", "getOriginData", "setOriginData", "<init>", "(FLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;[F[FLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;[ILjava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;[[I[I[[I[[I[[ILcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearData;Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearData;Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearData;[B[B[B)V", "Companion", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class CameraRearConfig {
    private static final int CAMERA_MASTER_TELE = 1;
    private static final int CAMERA_MASTER_WIDE = 0;
    public static final Companion Companion = new Companion(null);
    public static final int FACE_PARAM_NUM = 4;
    public static final int FOCUS_RECT_LENGTH = 4;
    public static final int FORMAT_GRAY = 3;
    public static final int FORMAT_NV12 = 2;
    public static final int FORMAT_NV21 = 1;
    public static final int MAX_APS_FACE_ROI = 10;
    public static final int MAX_APS_SNAP_FACE_POINT_NUM = 296;
    public static final float VERSION_V2_1 = 2.1f;
    private final Float aecLuxIdx;
    private final float[] blurApertures;
    private final Integer blurStrength;
    private final float[] blurValue;
    private final Integer cameraRoll;
    private final Float curveVal;
    private CameraRearData depth;
    private final Integer depthHeight;
    private final Integer depthWidth;
    private final Integer distance;
    private final Float fNumber;
    private final int[] faceAngles;
    private final Integer faceCount;
    private final int[][] faces;
    private final int[] focusRect;
    private final Boolean focusRectValid;
    private final Integer focusRoiType;
    private final Integer focusX;
    private final Integer focusY;
    private final Integer foregroundBlurScale;
    private final Integer isBigfaceEnable;
    private final Integer isMultisemsegEnable;
    private final Integer isPetsEnable;
    private final Boolean isTeleMaster;
    private final Integer iso;
    private final int[][] keyInter;
    private final int[][] keyPointX;
    private final int[][] keyPointY;
    private final Integer lightSpotStrength;
    private final Integer masterType;
    private final Integer minEV;
    private final Integer mirrorEnable;
    private final Integer oplusBokehVersion;
    private CameraRearData origin;
    private byte[] originData;
    private byte[] rearDepthData;
    private byte[] rearSpotlightData;
    private final Integer refIndexEv;
    private final Integer refocusMode;
    private final Integer sceneMode;
    private final Integer shineLevel;
    private final Integer shineThres;
    private final Float shutter;
    private final Integer spotSharpenAmount;
    private final Integer spotSharpenRadius;
    private CameraRearData spotlight;
    private final Integer spotlightHeight;
    private final Integer spotlightWidth;
    private final Integer triggerLightSpotBright;
    private final float version;
    private final Integer zoomRatio;

    /* compiled from: CameraRearConfig.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eXT¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearConfig$Companion;", "", "()V", "CAMERA_MASTER_TELE", "", "CAMERA_MASTER_WIDE", "FACE_PARAM_NUM", "FOCUS_RECT_LENGTH", "FORMAT_GRAY", "FORMAT_NV12", "FORMAT_NV21", "MAX_APS_FACE_ROI", "MAX_APS_SNAP_FACE_POINT_NUM", "VERSION_V2_1", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public CameraRearConfig() {
        this(0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 524287, null);
    }

    public static /* synthetic */ void init$default(CameraRearConfig cameraRearConfig, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        cameraRearConfig.init(i, i2);
    }

    public final float component1() {
        return this.version;
    }

    public final Integer component10() {
        return this.spotlightWidth;
    }

    public final Integer component11() {
        return this.spotlightHeight;
    }

    public final Float component12() {
        return this.fNumber;
    }

    public final Integer component13() {
        return this.distance;
    }

    public final Boolean component14() {
        return this.isTeleMaster;
    }

    public final Integer component15() {
        return this.refIndexEv;
    }

    public final Integer component16() {
        return this.minEV;
    }

    public final Integer component17() {
        return this.sceneMode;
    }

    public final int[] component18() {
        return this.focusRect;
    }

    public final Boolean component19() {
        return this.focusRectValid;
    }

    public final Integer component2() {
        return this.depthWidth;
    }

    public final Integer component20() {
        return this.mirrorEnable;
    }

    public final Integer component21() {
        return this.refocusMode;
    }

    public final Integer component22() {
        return this.lightSpotStrength;
    }

    public final Integer component23() {
        return this.triggerLightSpotBright;
    }

    public final Float component24() {
        return this.curveVal;
    }

    public final Integer component25() {
        return this.shineThres;
    }

    public final Integer component26() {
        return this.shineLevel;
    }

    public final Integer component27() {
        return this.spotSharpenAmount;
    }

    public final Integer component28() {
        return this.spotSharpenRadius;
    }

    public final Integer component29() {
        return this.foregroundBlurScale;
    }

    public final Integer component3() {
        return this.depthHeight;
    }

    public final Integer component30() {
        return this.masterType;
    }

    public final Integer component31() {
        return this.isBigfaceEnable;
    }

    public final Integer component32() {
        return this.isPetsEnable;
    }

    public final Integer component33() {
        return this.isMultisemsegEnable;
    }

    public final Integer component34() {
        return this.oplusBokehVersion;
    }

    public final Integer component35() {
        return this.iso;
    }

    public final Integer component36() {
        return this.zoomRatio;
    }

    public final Integer component37() {
        return this.focusRoiType;
    }

    public final Float component38() {
        return this.shutter;
    }

    public final Float component39() {
        return this.aecLuxIdx;
    }

    public final Integer component4() {
        return this.focusX;
    }

    public final Integer component40() {
        return this.faceCount;
    }

    public final int[][] component41() {
        return this.faces;
    }

    public final int[] component42() {
        return this.faceAngles;
    }

    public final int[][] component43() {
        return this.keyPointX;
    }

    public final int[][] component44() {
        return this.keyPointY;
    }

    public final int[][] component45() {
        return this.keyInter;
    }

    public final CameraRearData component46() {
        return this.origin;
    }

    public final CameraRearData component47() {
        return this.depth;
    }

    public final CameraRearData component48() {
        return this.spotlight;
    }

    public final byte[] component49() {
        return this.rearSpotlightData;
    }

    public final Integer component5() {
        return this.focusY;
    }

    public final byte[] component50() {
        return this.rearDepthData;
    }

    public final byte[] component51() {
        return this.originData;
    }

    public final float[] component6() {
        return this.blurApertures;
    }

    public final float[] component7() {
        return this.blurValue;
    }

    public final Integer component8() {
        return this.blurStrength;
    }

    public final Integer component9() {
        return this.cameraRoll;
    }

    public final CameraRearConfig copy(float f, Integer num, Integer num2, Integer num3, Integer num4, float[] fArr, float[] fArr2, Integer num5, Integer num6, Integer num7, Integer num8, Float f2, Integer num9, Boolean bool, Integer num10, Integer num11, Integer num12, int[] iArr, Boolean bool2, Integer num13, Integer num14, Integer num15, Integer num16, Float f3, Integer num17, Integer num18, Integer num19, Integer num20, Integer num21, Integer num22, Integer num23, Integer num24, Integer num25, Integer num26, Integer num27, Integer num28, Integer num29, Float f4, Float f5, Integer num30, int[][] iArr2, int[] iArr3, int[][] iArr4, int[][] iArr5, int[][] iArr6, CameraRearData cameraRearData, CameraRearData cameraRearData2, CameraRearData cameraRearData3, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return new CameraRearConfig(f, num, num2, num3, num4, fArr, fArr2, num5, num6, num7, num8, f2, num9, bool, num10, num11, num12, iArr, bool2, num13, num14, num15, num16, f3, num17, num18, num19, num20, num21, num22, num23, num24, num25, num26, num27, num28, num29, f4, f5, num30, iArr2, iArr3, iArr4, iArr5, iArr6, cameraRearData, cameraRearData2, cameraRearData3, bArr, bArr2, bArr3);
    }

    public final mx2 createCameraBackBlurParams() {
        int i;
        int i2;
        float f;
        int i3;
        int i4;
        float f2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        float f3;
        mx2 mx2 = new mx2();
        mx2.b = Intrinsics.areEqual(this.isTeleMaster, Boolean.TRUE) ? 1 : 0;
        Integer num = this.minEV;
        int i22 = 0;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        mx2.e = i;
        Integer num2 = this.refIndexEv;
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = 0;
        }
        mx2.d = i2;
        Float f4 = this.fNumber;
        float f5 = 0.0f;
        if (f4 != null) {
            f = f4.floatValue();
        } else {
            f = 0.0f;
        }
        mx2.t = f;
        Integer num3 = this.distance;
        if (num3 != null) {
            i3 = num3.intValue();
        } else {
            i3 = 0;
        }
        mx2.c = i3;
        Integer num4 = this.sceneMode;
        if (num4 != null) {
            i4 = num4.intValue();
        } else {
            i4 = 0;
        }
        mx2.f7364a = i4;
        Float f6 = this.curveVal;
        if (f6 != null) {
            f2 = f6.floatValue();
        } else {
            f2 = 0.0f;
        }
        mx2.s = f2;
        Integer num5 = this.shineThres;
        if (num5 != null) {
            i5 = num5.intValue();
        } else {
            i5 = 0;
        }
        mx2.g = i5;
        Integer num6 = this.shineLevel;
        if (num6 != null) {
            i6 = num6.intValue();
        } else {
            i6 = 0;
        }
        mx2.h = i6;
        Integer num7 = this.spotSharpenAmount;
        if (num7 != null) {
            i7 = num7.intValue();
        } else {
            i7 = 0;
        }
        mx2.i = i7;
        Integer num8 = this.spotSharpenRadius;
        if (num8 != null) {
            i8 = num8.intValue();
        } else {
            i8 = 0;
        }
        mx2.j = i8;
        Integer num9 = this.foregroundBlurScale;
        if (num9 != null) {
            i9 = num9.intValue();
        } else {
            i9 = 0;
        }
        mx2.f = i9;
        Integer num10 = this.refocusMode;
        if (num10 != null) {
            i10 = num10.intValue();
        } else {
            i10 = 0;
        }
        mx2.k = i10;
        Integer num11 = this.lightSpotStrength;
        if (num11 != null) {
            i11 = num11.intValue();
        } else {
            i11 = 0;
        }
        mx2.l = i11;
        Integer num12 = this.triggerLightSpotBright;
        if (num12 != null) {
            i12 = num12.intValue();
        } else {
            i12 = 0;
        }
        mx2.m = i12;
        Integer num13 = this.masterType;
        if (num13 != null) {
            i13 = num13.intValue();
        } else {
            i13 = 0;
        }
        mx2.n = i13;
        Integer num14 = this.isBigfaceEnable;
        if (num14 != null) {
            i14 = num14.intValue();
        } else {
            i14 = 0;
        }
        mx2.p = i14;
        Integer num15 = this.isPetsEnable;
        if (num15 != null) {
            i15 = num15.intValue();
        } else {
            i15 = 0;
        }
        mx2.q = i15;
        Integer num16 = this.isMultisemsegEnable;
        if (num16 != null) {
            i16 = num16.intValue();
        } else {
            i16 = 0;
        }
        mx2.r = i16;
        Integer num17 = this.cameraRoll;
        if (num17 != null) {
            i17 = num17.intValue();
        } else {
            i17 = 0;
        }
        mx2.o = i17;
        Integer num18 = this.oplusBokehVersion;
        if (num18 != null) {
            i18 = num18.intValue();
        } else {
            i18 = 0;
        }
        mx2.u = i18;
        Integer num19 = this.iso;
        if (num19 != null) {
            i19 = num19.intValue();
        } else {
            i19 = 0;
        }
        mx2.v = i19;
        Integer num20 = this.zoomRatio;
        if (num20 != null) {
            i20 = num20.intValue();
        } else {
            i20 = 0;
        }
        mx2.w = i20;
        Integer num21 = this.focusRoiType;
        if (num21 != null) {
            i21 = num21.intValue();
        } else {
            i21 = 0;
        }
        mx2.x = i21;
        Float f7 = this.shutter;
        if (f7 != null) {
            f3 = f7.floatValue();
        } else {
            f3 = 0.0f;
        }
        mx2.y = f3;
        Float f8 = this.aecLuxIdx;
        if (f8 != null) {
            f5 = f8.floatValue();
        }
        mx2.z = f5;
        Integer num22 = this.faceCount;
        if (num22 != null) {
            i22 = num22.intValue();
        }
        mx2.A = i22;
        mx2.B = this.faceAngles;
        mx2.C = this.keyPointX;
        mx2.D = this.keyPointY;
        mx2.E = this.keyInter;
        return mx2;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(CameraRearConfig.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearConfig");
        CameraRearConfig cameraRearConfig = (CameraRearConfig) obj;
        if (this.version == cameraRearConfig.version) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !Intrinsics.areEqual(this.depthWidth, cameraRearConfig.depthWidth) || !Intrinsics.areEqual(this.depthHeight, cameraRearConfig.depthHeight) || !Intrinsics.areEqual(this.focusX, cameraRearConfig.focusX) || !Intrinsics.areEqual(this.focusY, cameraRearConfig.focusY) || !Intrinsics.areEqual(this.blurStrength, cameraRearConfig.blurStrength) || !Intrinsics.areEqual(this.cameraRoll, cameraRearConfig.cameraRoll) || !Intrinsics.areEqual(this.spotlightWidth, cameraRearConfig.spotlightWidth) || !Intrinsics.areEqual(this.spotlightHeight, cameraRearConfig.spotlightHeight) || !Intrinsics.areEqual(this.fNumber, cameraRearConfig.fNumber) || !Intrinsics.areEqual(this.distance, cameraRearConfig.distance) || !Intrinsics.areEqual(this.isTeleMaster, cameraRearConfig.isTeleMaster) || !Intrinsics.areEqual(this.refIndexEv, cameraRearConfig.refIndexEv) || !Intrinsics.areEqual(this.minEV, cameraRearConfig.minEV) || !Intrinsics.areEqual(this.sceneMode, cameraRearConfig.sceneMode) || !Intrinsics.areEqual(this.focusRectValid, cameraRearConfig.focusRectValid) || !Intrinsics.areEqual(this.mirrorEnable, cameraRearConfig.mirrorEnable) || !Intrinsics.areEqual(this.refocusMode, cameraRearConfig.refocusMode) || !Intrinsics.areEqual(this.lightSpotStrength, cameraRearConfig.lightSpotStrength) || !Intrinsics.areEqual(this.triggerLightSpotBright, cameraRearConfig.triggerLightSpotBright) || !Intrinsics.areEqual(this.curveVal, cameraRearConfig.curveVal) || !Intrinsics.areEqual(this.shineThres, cameraRearConfig.shineThres) || !Intrinsics.areEqual(this.shineLevel, cameraRearConfig.shineLevel) || !Intrinsics.areEqual(this.spotSharpenAmount, cameraRearConfig.spotSharpenAmount) || !Intrinsics.areEqual(this.spotSharpenRadius, cameraRearConfig.spotSharpenRadius) || !Intrinsics.areEqual(this.foregroundBlurScale, cameraRearConfig.foregroundBlurScale) || !Intrinsics.areEqual(this.masterType, cameraRearConfig.masterType) || !Intrinsics.areEqual(this.isBigfaceEnable, cameraRearConfig.isBigfaceEnable) || !Intrinsics.areEqual(this.isPetsEnable, cameraRearConfig.isPetsEnable) || !Intrinsics.areEqual(this.isMultisemsegEnable, cameraRearConfig.isMultisemsegEnable) || !Intrinsics.areEqual(this.oplusBokehVersion, cameraRearConfig.oplusBokehVersion) || !Intrinsics.areEqual(this.iso, cameraRearConfig.iso) || !Intrinsics.areEqual(this.zoomRatio, cameraRearConfig.zoomRatio) || !Intrinsics.areEqual(this.focusRoiType, cameraRearConfig.focusRoiType) || !Intrinsics.areEqual(this.shutter, cameraRearConfig.shutter) || !Intrinsics.areEqual(this.aecLuxIdx, cameraRearConfig.aecLuxIdx) || !Intrinsics.areEqual(this.faceCount, cameraRearConfig.faceCount)) {
            return false;
        }
        float[] fArr = this.blurApertures;
        if (fArr != null) {
            float[] fArr2 = cameraRearConfig.blurApertures;
            if (fArr2 == null || !Arrays.equals(fArr, fArr2)) {
                return false;
            }
        } else if (cameraRearConfig.blurApertures != null) {
            return false;
        }
        float[] fArr3 = this.blurValue;
        if (fArr3 != null) {
            float[] fArr4 = cameraRearConfig.blurValue;
            if (fArr4 == null || !Arrays.equals(fArr3, fArr4)) {
                return false;
            }
        } else if (cameraRearConfig.blurValue != null) {
            return false;
        }
        int[] iArr = this.focusRect;
        if (iArr != null) {
            int[] iArr2 = cameraRearConfig.focusRect;
            if (iArr2 == null || !Arrays.equals(iArr, iArr2)) {
                return false;
            }
        } else if (cameraRearConfig.focusRect != null) {
            return false;
        }
        if (!ArraysKt.contentDeepEquals(this.faces, cameraRearConfig.faces)) {
            return false;
        }
        int[] iArr3 = this.faceAngles;
        if (iArr3 != null) {
            int[] iArr4 = cameraRearConfig.faceAngles;
            if (iArr4 == null || !Arrays.equals(iArr3, iArr4)) {
                return false;
            }
        } else if (cameraRearConfig.faceAngles != null) {
            return false;
        }
        if (!ArraysKt.contentDeepEquals(this.keyPointX, cameraRearConfig.keyPointX) || !ArraysKt.contentDeepEquals(this.keyPointY, cameraRearConfig.keyPointY) || !ArraysKt.contentDeepEquals(this.keyInter, cameraRearConfig.keyInter) || !Intrinsics.areEqual(this.origin, cameraRearConfig.origin) || !Intrinsics.areEqual(this.depth, cameraRearConfig.depth) || !Intrinsics.areEqual(this.spotlight, cameraRearConfig.spotlight)) {
            return false;
        }
        byte[] bArr = this.rearSpotlightData;
        if (bArr != null) {
            byte[] bArr2 = cameraRearConfig.rearSpotlightData;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (cameraRearConfig.rearSpotlightData != null) {
            return false;
        }
        byte[] bArr3 = this.rearDepthData;
        if (bArr3 != null) {
            byte[] bArr4 = cameraRearConfig.rearDepthData;
            if (bArr4 == null || !Arrays.equals(bArr3, bArr4)) {
                return false;
            }
        } else if (cameraRearConfig.rearDepthData != null) {
            return false;
        }
        byte[] bArr5 = this.originData;
        if (bArr5 != null) {
            byte[] bArr6 = cameraRearConfig.originData;
            if (bArr6 == null || !Arrays.equals(bArr5, bArr6)) {
                return false;
            }
        } else if (cameraRearConfig.originData != null) {
            return false;
        }
        return true;
    }

    public final Float getAecLuxIdx() {
        return this.aecLuxIdx;
    }

    public final float[] getBlurApertures() {
        return this.blurApertures;
    }

    public final Integer getBlurStrength() {
        return this.blurStrength;
    }

    public final float[] getBlurValue() {
        return this.blurValue;
    }

    public final Integer getCameraRoll() {
        return this.cameraRoll;
    }

    public final Float getCurveVal() {
        return this.curveVal;
    }

    public final CameraRearData getDepth() {
        return this.depth;
    }

    public final Integer getDepthHeight() {
        return this.depthHeight;
    }

    public final Integer getDepthWidth() {
        return this.depthWidth;
    }

    public final Integer getDistance() {
        return this.distance;
    }

    public final Float getFNumber() {
        return this.fNumber;
    }

    public final int[] getFaceAngles() {
        return this.faceAngles;
    }

    public final Integer getFaceCount() {
        return this.faceCount;
    }

    public final int[][] getFaces() {
        return this.faces;
    }

    public final int[] getFocusRect() {
        return this.focusRect;
    }

    public final Boolean getFocusRectValid() {
        return this.focusRectValid;
    }

    public final Integer getFocusRoiType() {
        return this.focusRoiType;
    }

    public final Integer getFocusX() {
        return this.focusX;
    }

    public final Integer getFocusY() {
        return this.focusY;
    }

    public final Integer getForegroundBlurScale() {
        return this.foregroundBlurScale;
    }

    public final Integer getIso() {
        return this.iso;
    }

    public final int[][] getKeyInter() {
        return this.keyInter;
    }

    public final int[][] getKeyPointX() {
        return this.keyPointX;
    }

    public final int[][] getKeyPointY() {
        return this.keyPointY;
    }

    public final Integer getLightSpotStrength() {
        return this.lightSpotStrength;
    }

    public final Integer getMasterType() {
        return this.masterType;
    }

    public final Integer getMinEV() {
        return this.minEV;
    }

    public final Integer getMirrorEnable() {
        return this.mirrorEnable;
    }

    public final Integer getOplusBokehVersion() {
        return this.oplusBokehVersion;
    }

    public final CameraRearData getOrigin() {
        return this.origin;
    }

    public final byte[] getOriginData() {
        return this.originData;
    }

    public final CameraProcessConfig getProcessConfig() {
        int i;
        int i2;
        boolean z;
        int[][] iArr;
        Integer num = this.focusX;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        Integer num2 = this.focusY;
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = 0;
        }
        int[] iArr2 = this.focusRect;
        if (iArr2 == null) {
            iArr2 = new int[4];
        }
        Boolean bool = this.focusRectValid;
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = false;
        }
        int[][] iArr3 = this.faces;
        if (iArr3 == null) {
            int[][] iArr4 = new int[10];
            for (int i3 = 0; i3 < 10; i3++) {
                iArr4[i3] = new int[4];
            }
            iArr = iArr4;
        } else {
            iArr = iArr3;
        }
        return new CameraProcessConfig(i, i2, iArr2, z, iArr, 0.0f, 0.0f, 96, null);
    }

    public final byte[] getRearDepthData() {
        return this.rearDepthData;
    }

    public final byte[] getRearSpotlightData() {
        return this.rearSpotlightData;
    }

    public final Integer getRefIndexEv() {
        return this.refIndexEv;
    }

    public final Integer getRefocusMode() {
        return this.refocusMode;
    }

    public final Integer getSceneMode() {
        return this.sceneMode;
    }

    public final Integer getShineLevel() {
        return this.shineLevel;
    }

    public final Integer getShineThres() {
        return this.shineThres;
    }

    public final Float getShutter() {
        return this.shutter;
    }

    public final Integer getSpotSharpenAmount() {
        return this.spotSharpenAmount;
    }

    public final Integer getSpotSharpenRadius() {
        return this.spotSharpenRadius;
    }

    public final CameraRearData getSpotlight() {
        return this.spotlight;
    }

    public final Integer getSpotlightHeight() {
        return this.spotlightHeight;
    }

    public final Integer getSpotlightWidth() {
        return this.spotlightWidth;
    }

    public final Integer getTriggerLightSpotBright() {
        return this.triggerLightSpotBright;
    }

    public final float getVersion() {
        return this.version;
    }

    public final Integer getZoomRatio() {
        return this.zoomRatio;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int hashCode = Float.hashCode(this.version) * 31;
        Integer num = this.depthWidth;
        int i46 = 0;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        int i47 = (hashCode + i) * 31;
        Integer num2 = this.depthHeight;
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = 0;
        }
        int i48 = (i47 + i2) * 31;
        Integer num3 = this.focusX;
        if (num3 != null) {
            i3 = num3.intValue();
        } else {
            i3 = 0;
        }
        int i49 = (i48 + i3) * 31;
        Integer num4 = this.focusY;
        if (num4 != null) {
            i4 = num4.intValue();
        } else {
            i4 = 0;
        }
        int i50 = (i49 + i4) * 31;
        Integer num5 = this.blurStrength;
        if (num5 != null) {
            i5 = num5.intValue();
        } else {
            i5 = 0;
        }
        int i51 = (i50 + i5) * 31;
        Integer num6 = this.cameraRoll;
        if (num6 != null) {
            i6 = num6.intValue();
        } else {
            i6 = 0;
        }
        int i52 = (i51 + i6) * 31;
        Integer num7 = this.spotlightWidth;
        if (num7 != null) {
            i7 = num7.intValue();
        } else {
            i7 = 0;
        }
        int i53 = (i52 + i7) * 31;
        Integer num8 = this.spotlightHeight;
        if (num8 != null) {
            i8 = num8.intValue();
        } else {
            i8 = 0;
        }
        int i54 = (i53 + i8) * 31;
        Float f = this.fNumber;
        if (f != null) {
            i9 = f.hashCode();
        } else {
            i9 = 0;
        }
        int i55 = (i54 + i9) * 31;
        Integer num9 = this.distance;
        if (num9 != null) {
            i10 = num9.intValue();
        } else {
            i10 = 0;
        }
        int i56 = (i55 + i10) * 31;
        Boolean bool = this.isTeleMaster;
        if (bool != null) {
            i11 = bool.hashCode();
        } else {
            i11 = 0;
        }
        int i57 = (i56 + i11) * 31;
        Integer num10 = this.refIndexEv;
        if (num10 != null) {
            i12 = num10.intValue();
        } else {
            i12 = 0;
        }
        int i58 = (i57 + i12) * 31;
        Integer num11 = this.minEV;
        if (num11 != null) {
            i13 = num11.intValue();
        } else {
            i13 = 0;
        }
        int i59 = (i58 + i13) * 31;
        Integer num12 = this.sceneMode;
        if (num12 != null) {
            i14 = num12.intValue();
        } else {
            i14 = 0;
        }
        int i60 = (i59 + i14) * 31;
        Boolean bool2 = this.focusRectValid;
        if (bool2 != null) {
            i15 = bool2.hashCode();
        } else {
            i15 = 0;
        }
        int i61 = (i60 + i15) * 31;
        Integer num13 = this.mirrorEnable;
        if (num13 != null) {
            i16 = num13.intValue();
        } else {
            i16 = 0;
        }
        int i62 = (i61 + i16) * 31;
        Integer num14 = this.refocusMode;
        if (num14 != null) {
            i17 = num14.intValue();
        } else {
            i17 = 0;
        }
        int i63 = (i62 + i17) * 31;
        Integer num15 = this.lightSpotStrength;
        if (num15 != null) {
            i18 = num15.intValue();
        } else {
            i18 = 0;
        }
        int i64 = (i63 + i18) * 31;
        Integer num16 = this.triggerLightSpotBright;
        if (num16 != null) {
            i19 = num16.intValue();
        } else {
            i19 = 0;
        }
        int i65 = (i64 + i19) * 31;
        Float f2 = this.curveVal;
        if (f2 != null) {
            i20 = f2.hashCode();
        } else {
            i20 = 0;
        }
        int i66 = (i65 + i20) * 31;
        Integer num17 = this.shineThres;
        if (num17 != null) {
            i21 = num17.intValue();
        } else {
            i21 = 0;
        }
        int i67 = (i66 + i21) * 31;
        Integer num18 = this.shineLevel;
        if (num18 != null) {
            i22 = num18.intValue();
        } else {
            i22 = 0;
        }
        int i68 = (i67 + i22) * 31;
        Integer num19 = this.spotSharpenAmount;
        if (num19 != null) {
            i23 = num19.intValue();
        } else {
            i23 = 0;
        }
        int i69 = (i68 + i23) * 31;
        Integer num20 = this.spotSharpenRadius;
        if (num20 != null) {
            i24 = num20.intValue();
        } else {
            i24 = 0;
        }
        int i70 = (i69 + i24) * 31;
        Integer num21 = this.foregroundBlurScale;
        if (num21 != null) {
            i25 = num21.intValue();
        } else {
            i25 = 0;
        }
        int i71 = (i70 + i25) * 31;
        Integer num22 = this.masterType;
        if (num22 != null) {
            i26 = num22.intValue();
        } else {
            i26 = 0;
        }
        int i72 = (i71 + i26) * 31;
        Integer num23 = this.isBigfaceEnable;
        if (num23 != null) {
            i27 = num23.intValue();
        } else {
            i27 = 0;
        }
        int i73 = (i72 + i27) * 31;
        Integer num24 = this.isPetsEnable;
        if (num24 != null) {
            i28 = num24.intValue();
        } else {
            i28 = 0;
        }
        int i74 = (i73 + i28) * 31;
        Integer num25 = this.isMultisemsegEnable;
        if (num25 != null) {
            i29 = num25.intValue();
        } else {
            i29 = 0;
        }
        int i75 = (i74 + i29) * 31;
        Integer num26 = this.oplusBokehVersion;
        if (num26 != null) {
            i30 = num26.intValue();
        } else {
            i30 = 0;
        }
        int i76 = (i75 + i30) * 31;
        Integer num27 = this.iso;
        if (num27 != null) {
            i31 = num27.intValue();
        } else {
            i31 = 0;
        }
        int i77 = (i76 + i31) * 31;
        Integer num28 = this.zoomRatio;
        if (num28 != null) {
            i32 = num28.intValue();
        } else {
            i32 = 0;
        }
        int i78 = (i77 + i32) * 31;
        Integer num29 = this.focusRoiType;
        if (num29 != null) {
            i33 = num29.intValue();
        } else {
            i33 = 0;
        }
        int i79 = (i78 + i33) * 31;
        Float f3 = this.shutter;
        if (f3 != null) {
            i34 = f3.hashCode();
        } else {
            i34 = 0;
        }
        int i80 = (i79 + i34) * 31;
        Float f4 = this.aecLuxIdx;
        if (f4 != null) {
            i35 = f4.hashCode();
        } else {
            i35 = 0;
        }
        int i81 = (i80 + i35) * 31;
        Integer num30 = this.faceCount;
        if (num30 != null) {
            i36 = num30.intValue();
        } else {
            i36 = 0;
        }
        int i82 = (i81 + i36) * 31;
        float[] fArr = this.blurApertures;
        if (fArr != null) {
            i37 = Arrays.hashCode(fArr);
        } else {
            i37 = 0;
        }
        int i83 = (i82 + i37) * 31;
        float[] fArr2 = this.blurValue;
        if (fArr2 != null) {
            i38 = Arrays.hashCode(fArr2);
        } else {
            i38 = 0;
        }
        int i84 = (i83 + i38) * 31;
        int[] iArr = this.focusRect;
        if (iArr != null) {
            i39 = Arrays.hashCode(iArr);
        } else {
            i39 = 0;
        }
        int contentDeepHashCode = (ArraysKt.contentDeepHashCode(this.faces) + ((i84 + i39) * 31)) * 31;
        int[] iArr2 = this.faceAngles;
        if (iArr2 != null) {
            i40 = Arrays.hashCode(iArr2);
        } else {
            i40 = 0;
        }
        int contentDeepHashCode2 = ArraysKt.contentDeepHashCode(this.keyPointX);
        int contentDeepHashCode3 = (ArraysKt.contentDeepHashCode(this.keyInter) + ((ArraysKt.contentDeepHashCode(this.keyPointY) + ((contentDeepHashCode2 + ((contentDeepHashCode + i40) * 31)) * 31)) * 31)) * 31;
        CameraRearData cameraRearData = this.origin;
        if (cameraRearData != null) {
            i41 = cameraRearData.hashCode();
        } else {
            i41 = 0;
        }
        int i85 = (contentDeepHashCode3 + i41) * 31;
        CameraRearData cameraRearData2 = this.depth;
        if (cameraRearData2 != null) {
            i42 = cameraRearData2.hashCode();
        } else {
            i42 = 0;
        }
        int i86 = (i85 + i42) * 31;
        CameraRearData cameraRearData3 = this.spotlight;
        if (cameraRearData3 != null) {
            i43 = cameraRearData3.hashCode();
        } else {
            i43 = 0;
        }
        int i87 = (i86 + i43) * 31;
        byte[] bArr = this.rearSpotlightData;
        if (bArr != null) {
            i44 = Arrays.hashCode(bArr);
        } else {
            i44 = 0;
        }
        int i88 = (i87 + i44) * 31;
        byte[] bArr2 = this.rearDepthData;
        if (bArr2 != null) {
            i45 = Arrays.hashCode(bArr2);
        } else {
            i45 = 0;
        }
        int i89 = (i88 + i45) * 31;
        byte[] bArr3 = this.originData;
        if (bArr3 != null) {
            i46 = Arrays.hashCode(bArr3);
        }
        return i89 + i46;
    }

    public final void init(int i, int i2) {
        int i3;
        int i4;
        int i5;
        this.origin = new CameraRearData(i, i2, 1, this.originData, false, null, 32, null);
        Integer num = this.depthWidth;
        int i6 = 0;
        if (num != null) {
            i3 = num.intValue();
        } else {
            i3 = 0;
        }
        Integer num2 = this.depthHeight;
        if (num2 != null) {
            i4 = num2.intValue();
        } else {
            i4 = 0;
        }
        this.depth = new CameraRearData(i3, i4, 3, this.rearDepthData, true, null, 32, null);
        byte[] bArr = this.rearSpotlightData;
        if (bArr != null && this.version >= 2.1f) {
            Integer num3 = this.spotlightWidth;
            if (num3 != null) {
                i5 = num3.intValue();
            } else {
                i5 = 0;
            }
            Integer num4 = this.spotlightHeight;
            if (num4 != null) {
                i6 = num4.intValue();
            }
            this.spotlight = new CameraRearData(i5, i6, 3, bArr, true, null, 32, null);
        }
    }

    public final Integer isBigfaceEnable() {
        return this.isBigfaceEnable;
    }

    public final Integer isMultisemsegEnable() {
        return this.isMultisemsegEnable;
    }

    public final Integer isPetsEnable() {
        return this.isPetsEnable;
    }

    public final Boolean isTeleMaster() {
        return this.isTeleMaster;
    }

    public final void setDepth(CameraRearData cameraRearData) {
        this.depth = cameraRearData;
    }

    public final void setOrigin(CameraRearData cameraRearData) {
        this.origin = cameraRearData;
    }

    public final void setOriginData(byte[] bArr) {
        this.originData = bArr;
    }

    public final void setRearDepthData(byte[] bArr) {
        this.rearDepthData = bArr;
    }

    public final void setRearSpotlightData(byte[] bArr) {
        this.rearSpotlightData = bArr;
    }

    public final void setSpotlight(CameraRearData cameraRearData) {
        this.spotlight = cameraRearData;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CameraRearConfig(version=");
        sb.append(this.version);
        sb.append(", depthWidth=");
        sb.append(this.depthWidth);
        sb.append(", depthHeight=");
        sb.append(this.depthHeight);
        sb.append(", focusX=");
        sb.append(this.focusX);
        sb.append(", focusY=");
        sb.append(this.focusY);
        sb.append(", blurApertures=");
        zd8.a(this.blurApertures, sb, ", blurValue=");
        zd8.a(this.blurValue, sb, ", blurStrength=");
        sb.append(this.blurStrength);
        sb.append(", cameraRoll=");
        sb.append(this.cameraRoll);
        sb.append(", spotlightWidth=");
        sb.append(this.spotlightWidth);
        sb.append(", spotlightHeight=");
        sb.append(this.spotlightHeight);
        sb.append(", fNumber=");
        sb.append(this.fNumber);
        sb.append(", distance=");
        sb.append(this.distance);
        sb.append(", isTeleMaster=");
        sb.append(this.isTeleMaster);
        sb.append(", refIndexEv=");
        sb.append(this.refIndexEv);
        sb.append(", minEV=");
        sb.append(this.minEV);
        sb.append(", sceneMode=");
        sb.append(this.sceneMode);
        sb.append(", focusRect=");
        dl2.b(this.focusRect, sb, ", focusRectValid=");
        sb.append(this.focusRectValid);
        sb.append(", mirrorEnable=");
        sb.append(this.mirrorEnable);
        sb.append(", refocusMode=");
        sb.append(this.refocusMode);
        sb.append(", lightSpotStrength=");
        sb.append(this.lightSpotStrength);
        sb.append(", triggerLightSpotBright=");
        sb.append(this.triggerLightSpotBright);
        sb.append(", curveVal=");
        sb.append(this.curveVal);
        sb.append(", shineThres=");
        sb.append(this.shineThres);
        sb.append(", shineLevel=");
        sb.append(this.shineLevel);
        sb.append(", spotSharpenAmount=");
        sb.append(this.spotSharpenAmount);
        sb.append(", spotSharpenRadius=");
        sb.append(this.spotSharpenRadius);
        sb.append(", foregroundBlurScale=");
        sb.append(this.foregroundBlurScale);
        sb.append(", masterType=");
        sb.append(this.masterType);
        sb.append(", isBigfaceEnable=");
        sb.append(this.isBigfaceEnable);
        sb.append(", isPetsEnable=");
        sb.append(this.isPetsEnable);
        sb.append(", isMultisemsegEnable=");
        sb.append(this.isMultisemsegEnable);
        sb.append(", oplusBokehVersion=");
        sb.append(this.oplusBokehVersion);
        sb.append(", iso=");
        sb.append(this.iso);
        sb.append(", zoomRatio=");
        sb.append(this.zoomRatio);
        sb.append(", focusRoiType=");
        sb.append(this.focusRoiType);
        sb.append(", shutter=");
        sb.append(this.shutter);
        sb.append(", aecLuxIdx=");
        sb.append(this.aecLuxIdx);
        sb.append(", faceCount=");
        sb.append(this.faceCount);
        sb.append(", faces=");
        sb.append(Arrays.toString(this.faces));
        sb.append(", faceAngles=");
        dl2.b(this.faceAngles, sb, ", keyPointX=");
        sb.append(Arrays.toString(this.keyPointX));
        sb.append(", keyPointY=");
        sb.append(Arrays.toString(this.keyPointY));
        sb.append(", keyInter=");
        sb.append(Arrays.toString(this.keyInter));
        sb.append(", origin=");
        sb.append(this.origin);
        sb.append(", depth=");
        sb.append(this.depth);
        sb.append(", spotlight=");
        sb.append(this.spotlight);
        sb.append(", rearSpotlightData=");
        tb.b(this.rearSpotlightData, sb, ", rearDepthData=");
        tb.b(this.rearDepthData, sb, ", originData=");
        sb.append(Arrays.toString(this.originData));
        sb.append(')');
        return sb.toString();
    }

    public CameraRearConfig(float f, Integer num, Integer num2, Integer num3, Integer num4, float[] fArr, float[] fArr2, Integer num5, Integer num6, Integer num7, Integer num8, Float f2, Integer num9, Boolean bool, Integer num10, Integer num11, Integer num12, int[] iArr, Boolean bool2, Integer num13, Integer num14, Integer num15, Integer num16, Float f3, Integer num17, Integer num18, Integer num19, Integer num20, Integer num21, Integer num22, Integer num23, Integer num24, Integer num25, Integer num26, Integer num27, Integer num28, Integer num29, Float f4, Float f5, Integer num30, int[][] iArr2, int[] iArr3, int[][] iArr4, int[][] iArr5, int[][] iArr6, CameraRearData cameraRearData, CameraRearData cameraRearData2, CameraRearData cameraRearData3, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.version = f;
        this.depthWidth = num;
        this.depthHeight = num2;
        this.focusX = num3;
        this.focusY = num4;
        this.blurApertures = fArr;
        this.blurValue = fArr2;
        this.blurStrength = num5;
        this.cameraRoll = num6;
        this.spotlightWidth = num7;
        this.spotlightHeight = num8;
        this.fNumber = f2;
        this.distance = num9;
        this.isTeleMaster = bool;
        this.refIndexEv = num10;
        this.minEV = num11;
        this.sceneMode = num12;
        this.focusRect = iArr;
        this.focusRectValid = bool2;
        this.mirrorEnable = num13;
        this.refocusMode = num14;
        this.lightSpotStrength = num15;
        this.triggerLightSpotBright = num16;
        this.curveVal = f3;
        this.shineThres = num17;
        this.shineLevel = num18;
        this.spotSharpenAmount = num19;
        this.spotSharpenRadius = num20;
        this.foregroundBlurScale = num21;
        this.masterType = num22;
        this.isBigfaceEnable = num23;
        this.isPetsEnable = num24;
        this.isMultisemsegEnable = num25;
        this.oplusBokehVersion = num26;
        this.iso = num27;
        this.zoomRatio = num28;
        this.focusRoiType = num29;
        this.shutter = f4;
        this.aecLuxIdx = f5;
        this.faceCount = num30;
        this.faces = iArr2;
        this.faceAngles = iArr3;
        this.keyPointX = iArr4;
        this.keyPointY = iArr5;
        this.keyInter = iArr6;
        this.origin = cameraRearData;
        this.depth = cameraRearData2;
        this.spotlight = cameraRearData3;
        this.rearSpotlightData = bArr;
        this.rearDepthData = bArr2;
        this.originData = bArr3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ CameraRearConfig(float r44, java.lang.Integer r45, java.lang.Integer r46, java.lang.Integer r47, java.lang.Integer r48, float[] r49, float[] r50, java.lang.Integer r51, java.lang.Integer r52, java.lang.Integer r53, java.lang.Integer r54, java.lang.Float r55, java.lang.Integer r56, java.lang.Boolean r57, java.lang.Integer r58, java.lang.Integer r59, java.lang.Integer r60, int[] r61, java.lang.Boolean r62, java.lang.Integer r63, java.lang.Integer r64, java.lang.Integer r65, java.lang.Integer r66, java.lang.Float r67, java.lang.Integer r68, java.lang.Integer r69, java.lang.Integer r70, java.lang.Integer r71, java.lang.Integer r72, java.lang.Integer r73, java.lang.Integer r74, java.lang.Integer r75, java.lang.Integer r76, java.lang.Integer r77, java.lang.Integer r78, java.lang.Integer r79, java.lang.Integer r80, java.lang.Float r81, java.lang.Float r82, java.lang.Integer r83, int[][] r84, int[] r85, int[][] r86, int[][] r87, int[][] r88, com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearData r89, com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearData r90, com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearData r91, byte[] r92, byte[] r93, byte[] r94, int r95, int r96, kotlin.jvm.internal.DefaultConstructorMarker r97) {
        /*
        // Method dump skipped, instructions count: 749
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearConfig.<init>(float, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, float[], float[], java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Float, java.lang.Integer, java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, int[], java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Float, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Float, java.lang.Float, java.lang.Integer, int[][], int[], int[][], int[][], int[][], com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearData, com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearData, com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearData, byte[], byte[], byte[], int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
