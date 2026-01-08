package com.oplus.tbluniformeditor.plugins.portraitblur.data.frontblur;

import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.fc8;
import com.oplus.aiunit.vision.jt9;
import com.oplus.aiunit.vision.q6o;
import com.oplus.aiunit.vision.sx2;
import com.oplus.aiunit.vision.tb;
import com.oplus.aiunit.vision.tx2;
import com.oplus.aiunit.vision.zd8;
import com.oplus.gallery.plugins.portraitblur.file.ArcSoftFrontConfig;
import com.oplus.gallery.plugins.portraitblur.file.ArcSoftFrontMatteInfo;
import com.oplus.gallery.plugins.portraitblur.file.ArcSoftImageData;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: CameraFrontConfig.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\u0015\n\u0002\b\r\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b2\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bB\b\b\u0018\u00002\u00020\u0001B\u0004\u0012\b\b\u0002\u0010?\u001a\u00020\r\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010V\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010W\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010X\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010^\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010_\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010`\u001a\u0004\u0018\u000103\u0012\n\b\u0002\u0010a\u001a\u0004\u0018\u000103\u0012\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010d\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010e\u001a\u0004\u0018\u000109\u0012\n\b\u0002\u0010f\u001a\u0004\u0018\u000109\u0012\n\b\u0002\u0010g\u001a\u0004\u0018\u000109\u0012\n\b\u0002\u0010h\u001a\u0004\u0018\u000109\u0012\n\b\u0002\u0010i\u001a\u0004\u0018\u000109¢\u0006\u0006\bÂ\u0001\u0010Ã\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u0007\u001a\u00020\u0006J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0016J\t\u0010\u000e\u001a\u00020\rHÆ\u0003J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0010J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0010J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0010J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0010J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0010J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0010J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0010J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0010J\u0012\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b \u0010\u0010J\u0012\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b!\u0010\u0010J\u0012\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\"\u0010\u0010J\u0012\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b#\u0010\u0010J\u0012\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b$\u0010\u0010J\u000b\u0010&\u001a\u0004\u0018\u00010%HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010%HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010%HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010%HÆ\u0003J\u0012\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b,\u0010+J\u0012\u0010-\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b-\u0010\u0010J\u0012\u0010.\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b.\u0010\u0010J\u0012\u0010/\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b/\u0010\u0010J\u0012\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b2\u0010\u0010J\u000b\u00104\u001a\u0004\u0018\u000103HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u000103HÆ\u0003J\u0012\u00106\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b6\u0010\u0010J\u0012\u00107\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b7\u0010\u0010J\u0012\u00108\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b8\u0010+J\u000b\u0010:\u001a\u0004\u0018\u000109HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u000109HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u000109HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u000109HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u000109HÆ\u0003J\u0004\u0010j\u001a\u00020\u00002\b\b\u0002\u0010?\u001a\u00020\r2\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010Z\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010]\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010^\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010`\u001a\u0004\u0018\u0001032\n\b\u0002\u0010a\u001a\u0004\u0018\u0001032\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010d\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010e\u001a\u0004\u0018\u0001092\n\b\u0002\u0010f\u001a\u0004\u0018\u0001092\n\b\u0002\u0010g\u001a\u0004\u0018\u0001092\n\b\u0002\u0010h\u001a\u0004\u0018\u0001092\n\b\u0002\u0010i\u001a\u0004\u0018\u000109HÆ\u0001¢\u0006\u0004\bj\u0010kJ\t\u0010m\u001a\u00020lHÖ\u0001J\b\u0010o\u001a\u00020nH\u0002J\b\u0010q\u001a\u00020pH\u0002J\b\u0010r\u001a\u00020nH\u0002J\b\u0010s\u001a\u00020nH\u0002J\u0018\u0010v\u001a\u0012\u0012\u0004\u0012\u00020%0tj\b\u0012\u0004\u0012\u00020%`uH\u0002J+\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0w*\u0012\u0012\u0004\u0012\u00020%0tj\b\u0012\u0004\u0012\u00020%`uH\u0002¢\u0006\u0004\bx\u0010yJ\b\u0010z\u001a\u00020nH\u0002J\b\u0010{\u001a\u00020nH\u0002J\b\u0010}\u001a\u00020|H\u0002J\b\u0010~\u001a\u00020|H\u0002J\b\u0010\u001a\u00020|H\u0002J\t\u0010\u0001\u001a\u00020|H\u0002J\t\u0010\u0001\u001a\u00020|H\u0002J\n\u0010\u0001\u001a\u00030\u0001H\u0002J\u0019\u0010\u0001\u001a\u0012\u0012\u0004\u0012\u00020%0tj\b\u0012\u0004\u0012\u00020%`uH\u0002R\u001a\u0010?\u001a\u00020\r8\u0006¢\u0006\u000f\n\u0005\b?\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001R\u001b\u0010@\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\b@\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010A\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bA\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010B\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bB\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010C\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bC\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010D\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bD\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010E\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bE\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010F\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bF\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010G\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bG\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010H\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bH\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010I\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bI\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010J\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bJ\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010K\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bK\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010L\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bL\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010M\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bM\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010N\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bN\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010O\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bO\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010P\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bP\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010Q\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bQ\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010R\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bR\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010S\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bS\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001b\u0010T\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bT\u0010\u0001\u001a\u0005\b\u0001\u0010\u0010R\u001c\u0010U\u001a\u0004\u0018\u00010%8\u0006¢\u0006\u000f\n\u0005\bU\u0010\u0001\u001a\u0006\b\u0001\u0010 \u0001R\u001c\u0010V\u001a\u0004\u0018\u00010%8\u0006¢\u0006\u000f\n\u0005\bV\u0010\u0001\u001a\u0006\b¡\u0001\u0010 \u0001R\u001c\u0010W\u001a\u0004\u0018\u00010%8\u0006¢\u0006\u000f\n\u0005\bW\u0010\u0001\u001a\u0006\b¢\u0001\u0010 \u0001R\u001c\u0010X\u001a\u0004\u0018\u00010%8\u0006¢\u0006\u000f\n\u0005\bX\u0010\u0001\u001a\u0006\b£\u0001\u0010 \u0001R(\u0010Y\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0016\n\u0005\bY\u0010¤\u0001\u001a\u0005\b¥\u0001\u0010+\"\u0006\b¦\u0001\u0010§\u0001R\u001b\u0010Z\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\u000e\n\u0005\bZ\u0010¤\u0001\u001a\u0005\b¨\u0001\u0010+R\u001b\u0010[\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\b[\u0010\u0001\u001a\u0005\b©\u0001\u0010\u0010R\u001b\u0010\\\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\b\\\u0010\u0001\u001a\u0005\bª\u0001\u0010\u0010R\u001b\u0010]\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\b]\u0010\u0001\u001a\u0005\b«\u0001\u0010\u0010R\u001a\u0010^\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\r\n\u0005\b^\u0010¬\u0001\u001a\u0004\b^\u00101R\u001b\u0010_\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\b_\u0010\u0001\u001a\u0005\b­\u0001\u0010\u0010R\u001c\u0010`\u001a\u0004\u0018\u0001038\u0006¢\u0006\u000f\n\u0005\b`\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001R\u001c\u0010a\u001a\u0004\u0018\u0001038\u0006¢\u0006\u000f\n\u0005\ba\u0010®\u0001\u001a\u0006\b±\u0001\u0010°\u0001R\u001b\u0010b\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bb\u0010\u0001\u001a\u0005\b²\u0001\u0010\u0010R\u001b\u0010c\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\u000e\n\u0005\bc\u0010\u0001\u001a\u0005\b³\u0001\u0010\u0010R\u001b\u0010d\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\u000e\n\u0005\bd\u0010¤\u0001\u001a\u0005\b´\u0001\u0010+R)\u0010e\u001a\u0004\u0018\u0001098\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\be\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R)\u0010f\u001a\u0004\u0018\u0001098\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bf\u0010µ\u0001\u001a\u0006\bº\u0001\u0010·\u0001\"\u0006\b»\u0001\u0010¹\u0001R)\u0010g\u001a\u0004\u0018\u0001098\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bg\u0010µ\u0001\u001a\u0006\b¼\u0001\u0010·\u0001\"\u0006\b½\u0001\u0010¹\u0001R)\u0010h\u001a\u0004\u0018\u0001098\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bh\u0010µ\u0001\u001a\u0006\b¾\u0001\u0010·\u0001\"\u0006\b¿\u0001\u0010¹\u0001R)\u0010i\u001a\u0004\u0018\u0001098\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\bi\u0010µ\u0001\u001a\u0006\bÀ\u0001\u0010·\u0001\"\u0006\bÁ\u0001\u0010¹\u0001¨\u0006Ä\u0001"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/frontblur/CameraFrontConfig;", "", "Lcom/oplus/aiunit/vision/jt9;", "hdrTransformProcessParameter", "Lcom/oplus/aiunit/vision/fc8;", "asFrontBlurInitParameter", "Lcom/oplus/gallery/plugins/portraitblur/file/ArcSoftFrontConfig;", "asArcFrontBlurInitParameter", "other", "", "equals", "", "hashCode", "", "component1", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "", "component23", "component24", "component25", "component26", "component27", "()Ljava/lang/Float;", "component28", "component29", "component30", "component31", "component32", "()Ljava/lang/Boolean;", "component33", "", "component34", "component35", "component36", "component37", "component38", "", "component39", "component40", "component41", "component42", "component43", "version", "depthWidth", "depthHeight", "segmentWidth", "segmentHeight", "hairmaskWidth", "hairmaskHeight", "matteinfoWidth", "matteinfoHeight", "startXSrc", "startYSrc", "widthSrc", "heightSrc", "negevimgWidth", "negevimgHeight", "format", "width", "height", "widthPadding", "heightPadding", "rotation", "faceCount", "faceLeft", "faceTop", "faceWidth", "faceHeight", "blurStrength", "lightStrength", "iso", "lux", "refocusModeAps", "isNegEVImgEnable", "mRenderMode", "blurApertures", "blurValue", "mirrorEnable", "cameraRoll", "fNumber", "negevImgData", "depthImgData", "hairMaskImgData", "grayImgData", "segmentImgData", "copy", "(FLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;[I[I[I[ILjava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;[F[FLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;[B[B[B[B[B)Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/frontblur/CameraFrontConfig;", "", "toString", "Lcom/oplus/aiunit/vision/sx2;", "asSegment", "Lcom/oplus/aiunit/vision/tx2;", "asMatteInfo", "asGrayImg", "asHairMask", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "asFaceRect", "", "asNotEmptyIntArrays", "(Ljava/util/ArrayList;)[[I", "asDepth", "asNegevImg", "Lcom/oplus/gallery/plugins/portraitblur/file/ArcSoftImageData;", "asArcDepth", "asArcSegment", "asArcHairMask", "asArcNegevImg", "asArcGrayImg", "Lcom/oplus/gallery/plugins/portraitblur/file/ArcSoftFrontMatteInfo;", "asArcMatteInfo", "asArcFaceRect", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getVersion", "()F", "Ljava/lang/Integer;", "getDepthWidth", "getDepthHeight", "getSegmentWidth", "getSegmentHeight", "getHairmaskWidth", "getHairmaskHeight", "getMatteinfoWidth", "getMatteinfoHeight", "getStartXSrc", "getStartYSrc", "getWidthSrc", "getHeightSrc", "getNegevimgWidth", "getNegevimgHeight", "getFormat", "getWidth", "getHeight", "getWidthPadding", "getHeightPadding", "getRotation", "getFaceCount", "[I", "getFaceLeft", "()[I", "getFaceTop", "getFaceWidth", "getFaceHeight", "Ljava/lang/Float;", "getBlurStrength", "setBlurStrength", "(Ljava/lang/Float;)V", "getLightStrength", "getIso", "getLux", "getRefocusModeAps", "Ljava/lang/Boolean;", "getMRenderMode", "[F", "getBlurApertures", "()[F", "getBlurValue", "getMirrorEnable", "getCameraRoll", "getFNumber", "[B", "getNegevImgData", "()[B", "setNegevImgData", "([B)V", "getDepthImgData", "setDepthImgData", "getHairMaskImgData", "setHairMaskImgData", "getGrayImgData", "setGrayImgData", "getSegmentImgData", "setSegmentImgData", "<init>", "(FLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;[I[I[I[ILjava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;[F[FLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;[B[B[B[B[B)V", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nCameraFrontConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraFrontConfig.kt\ncom/oplus/tbluniformeditor/plugins/portraitblur/data/frontblur/CameraFrontConfig\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,534:1\n12504#2,2:535\n*S KotlinDebug\n*F\n+ 1 CameraFrontConfig.kt\ncom/oplus/tbluniformeditor/plugins/portraitblur/data/frontblur/CameraFrontConfig\n*L\n232#1:535,2\n*E\n"})
/* loaded from: classes3.dex */
public final class CameraFrontConfig {
    private final float[] blurApertures;
    private Float blurStrength;
    private final float[] blurValue;
    private final Integer cameraRoll;
    private final Integer depthHeight;
    private byte[] depthImgData;
    private final Integer depthWidth;
    private final Float fNumber;
    private final Integer faceCount;
    private final int[] faceHeight;
    private final int[] faceLeft;
    private final int[] faceTop;
    private final int[] faceWidth;
    private final Integer format;
    private byte[] grayImgData;
    private byte[] hairMaskImgData;
    private final Integer hairmaskHeight;
    private final Integer hairmaskWidth;
    private final Integer height;
    private final Integer heightPadding;
    private final Integer heightSrc;
    private final Boolean isNegEVImgEnable;
    private final Integer iso;
    private final Float lightStrength;
    private final Integer lux;
    private final Integer mRenderMode;
    private final Integer matteinfoHeight;
    private final Integer matteinfoWidth;
    private final Integer mirrorEnable;
    private byte[] negevImgData;
    private final Integer negevimgHeight;
    private final Integer negevimgWidth;
    private final Integer refocusModeAps;
    private final Integer rotation;
    private final Integer segmentHeight;
    private byte[] segmentImgData;
    private final Integer segmentWidth;
    private final Integer startXSrc;
    private final Integer startYSrc;
    private final float version;
    private final Integer width;
    private final Integer widthPadding;
    private final Integer widthSrc;

    public CameraFrontConfig() {
        this(0.0f, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 2047, null);
    }

    private final ArcSoftImageData asArcDepth() {
        ArcSoftImageData arcSoftImageData = new ArcSoftImageData();
        Integer num = this.depthWidth;
        if (num == null) {
            num = 0;
        }
        arcSoftImageData.setWidth(num);
        Integer num2 = this.depthHeight;
        if (num2 == null) {
            num2 = 0;
        }
        arcSoftImageData.setHeight(num2);
        arcSoftImageData.setVersion(Float.valueOf(this.version));
        arcSoftImageData.setData(this.depthImgData);
        arcSoftImageData.setOffset(0);
        arcSoftImageData.setLength(0);
        return arcSoftImageData;
    }

    private final ArrayList<int[]> asArcFaceRect() {
        ArrayList<int[]> arrayList = new ArrayList<>();
        int[] iArr = this.faceLeft;
        if (!(iArr == null || this.faceTop == null || this.faceWidth == null || this.faceHeight == null)) {
            int length = iArr.length;
            for (int i = 0; i < length; i++) {
                int i2 = this.faceLeft[i];
                int i3 = this.faceTop[i];
                arrayList.add(new int[]{i2, i3, this.faceWidth[i] + i2, this.faceHeight[i] + i3});
            }
        }
        return arrayList;
    }

    private final ArcSoftImageData asArcGrayImg() {
        ArcSoftImageData arcSoftImageData = new ArcSoftImageData();
        Integer num = this.matteinfoWidth;
        if (num == null) {
            num = 0;
        }
        arcSoftImageData.setWidth(num);
        Integer num2 = this.matteinfoHeight;
        if (num2 == null) {
            num2 = 0;
        }
        arcSoftImageData.setHeight(num2);
        arcSoftImageData.setVersion(Float.valueOf(this.version));
        arcSoftImageData.setOffset(0);
        arcSoftImageData.setLength(0);
        arcSoftImageData.setData(this.grayImgData);
        return arcSoftImageData;
    }

    private final ArcSoftImageData asArcHairMask() {
        ArcSoftImageData arcSoftImageData = new ArcSoftImageData();
        Integer num = this.hairmaskWidth;
        if (num == null) {
            num = 0;
        }
        arcSoftImageData.setWidth(num);
        Integer num2 = this.hairmaskHeight;
        if (num2 == null) {
            num2 = 0;
        }
        arcSoftImageData.setHeight(num2);
        arcSoftImageData.setVersion(Float.valueOf(this.version));
        arcSoftImageData.setData(this.hairMaskImgData);
        arcSoftImageData.setOffset(0);
        arcSoftImageData.setLength(0);
        return arcSoftImageData;
    }

    private final ArcSoftFrontMatteInfo asArcMatteInfo() {
        ArcSoftFrontMatteInfo arcSoftFrontMatteInfo = new ArcSoftFrontMatteInfo();
        Integer num = this.widthSrc;
        int i = 0;
        if (num == null) {
            num = 0;
        }
        arcSoftFrontMatteInfo.setWidthSrc(num);
        Integer num2 = this.heightSrc;
        if (num2 == null) {
            num2 = 0;
        }
        arcSoftFrontMatteInfo.setHeightSrc(num2);
        Integer num3 = this.startXSrc;
        if (num3 == null) {
            num3 = 0;
        }
        arcSoftFrontMatteInfo.setStartXSrc(num3);
        Integer num4 = this.startYSrc;
        if (num4 != null) {
            i = num4;
        }
        arcSoftFrontMatteInfo.setStartYSrc(i);
        arcSoftFrontMatteInfo.setGrayImg(asArcGrayImg());
        return arcSoftFrontMatteInfo;
    }

    private final ArcSoftImageData asArcNegevImg() {
        ArcSoftImageData arcSoftImageData = new ArcSoftImageData();
        Integer num = this.negevimgWidth;
        if (num == null) {
            num = 0;
        }
        arcSoftImageData.setWidth(num);
        Integer num2 = this.negevimgHeight;
        if (num2 == null) {
            num2 = 0;
        }
        arcSoftImageData.setHeight(num2);
        arcSoftImageData.setVersion(Float.valueOf(this.version));
        arcSoftImageData.setData(this.negevImgData);
        arcSoftImageData.setOffset(0);
        arcSoftImageData.setLength(0);
        return arcSoftImageData;
    }

    private final ArcSoftImageData asArcSegment() {
        ArcSoftImageData arcSoftImageData = new ArcSoftImageData();
        Integer num = this.segmentWidth;
        if (num == null) {
            num = 0;
        }
        arcSoftImageData.setWidth(num);
        Integer num2 = this.segmentHeight;
        if (num2 == null) {
            num2 = 0;
        }
        arcSoftImageData.setHeight(num2);
        arcSoftImageData.setVersion(Float.valueOf(this.version));
        arcSoftImageData.setData(this.segmentImgData);
        arcSoftImageData.setOffset(0);
        arcSoftImageData.setLength(0);
        return arcSoftImageData;
    }

    private final sx2 asDepth() {
        int i;
        sx2 sx2 = new sx2();
        Integer num = this.depthWidth;
        int i2 = 0;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        sx2.f10122a = i;
        Integer num2 = this.depthHeight;
        if (num2 != null) {
            i2 = num2.intValue();
        }
        sx2.b = i2;
        sx2.d = this.depthImgData;
        sx2.c = Float.valueOf(this.version);
        return sx2;
    }

    private final ArrayList<int[]> asFaceRect() {
        ArrayList<int[]> arrayList = new ArrayList<>();
        int[] iArr = this.faceLeft;
        if (!(iArr == null || this.faceTop == null || this.faceWidth == null || this.faceHeight == null)) {
            int length = iArr.length;
            for (int i = 0; i < length; i++) {
                int i2 = this.faceLeft[i];
                int i3 = this.faceTop[i];
                arrayList.add(new int[]{i2, i3, this.faceWidth[i] + i2, this.faceHeight[i] + i3});
            }
        }
        return arrayList;
    }

    private final sx2 asGrayImg() {
        int i;
        sx2 sx2 = new sx2();
        Integer num = this.matteinfoWidth;
        int i2 = 0;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        sx2.f10122a = i;
        Integer num2 = this.matteinfoHeight;
        if (num2 != null) {
            i2 = num2.intValue();
        }
        sx2.b = i2;
        sx2.d = this.grayImgData;
        sx2.c = Float.valueOf(this.version);
        return sx2;
    }

    private final sx2 asHairMask() {
        int i;
        sx2 sx2 = new sx2();
        Integer num = this.hairmaskWidth;
        int i2 = 0;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        sx2.f10122a = i;
        Integer num2 = this.hairmaskHeight;
        if (num2 != null) {
            i2 = num2.intValue();
        }
        sx2.b = i2;
        sx2.d = this.hairMaskImgData;
        sx2.c = Float.valueOf(this.version);
        return sx2;
    }

    private final tx2 asMatteInfo() {
        int i;
        int i2;
        int i3;
        tx2 tx2 = new tx2();
        Integer num = this.widthSrc;
        int i4 = 0;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        tx2.c = i;
        Integer num2 = this.heightSrc;
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = 0;
        }
        tx2.d = i2;
        tx2.e = asGrayImg();
        Integer num3 = this.startXSrc;
        if (num3 != null) {
            i3 = num3.intValue();
        } else {
            i3 = 0;
        }
        tx2.f10563a = i3;
        Integer num4 = this.startYSrc;
        if (num4 != null) {
            i4 = num4.intValue();
        }
        tx2.b = i4;
        return tx2;
    }

    private final sx2 asNegevImg() {
        int i;
        sx2 sx2 = new sx2();
        Integer num = this.negevimgWidth;
        int i2 = 0;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        sx2.f10122a = i;
        Integer num2 = this.negevimgHeight;
        if (num2 != null) {
            i2 = num2.intValue();
        }
        sx2.b = i2;
        sx2.d = this.negevImgData;
        sx2.c = Float.valueOf(this.version);
        return sx2;
    }

    private final int[][] asNotEmptyIntArrays(ArrayList<int[]> arrayList) {
        boolean z;
        boolean z2;
        int[][] iArr = new int[arrayList.size()];
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            int[] iArr2 = arrayList.get(i2);
            Intrinsics.checkNotNullExpressionValue(iArr2, "this[i]");
            int[] iArr3 = iArr2;
            int length = iArr3.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    z = false;
                    break;
                }
                z = true;
                if (iArr3[i3] != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    break;
                }
                i3++;
            }
            if (z) {
                iArr[i2] = arrayList.get(i2);
                i++;
            }
        }
        return (int[][]) ArraysKt.copyOfRange(iArr, 0, RangesKt.coerceAtLeast(i, 0));
    }

    private final sx2 asSegment() {
        int i;
        sx2 sx2 = new sx2();
        Integer num = this.segmentWidth;
        int i2 = 0;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        sx2.f10122a = i;
        Integer num2 = this.segmentHeight;
        if (num2 != null) {
            i2 = num2.intValue();
        }
        sx2.b = i2;
        sx2.d = this.segmentImgData;
        sx2.c = Float.valueOf(this.version);
        return sx2;
    }

    public final ArcSoftFrontConfig asArcFrontBlurInitParameter() {
        ArcSoftFrontConfig arcSoftFrontConfig = new ArcSoftFrontConfig();
        arcSoftFrontConfig.setVersion(this.version);
        arcSoftFrontConfig.setFormat(this.format);
        arcSoftFrontConfig.setWidth(this.width);
        arcSoftFrontConfig.setHeight(this.height);
        arcSoftFrontConfig.setWidthPadding(this.widthPadding);
        arcSoftFrontConfig.setHeightPadding(this.heightPadding);
        arcSoftFrontConfig.setRotation(this.rotation);
        arcSoftFrontConfig.setFaceCount(this.faceCount);
        arcSoftFrontConfig.setBlurStrength(this.blurStrength);
        arcSoftFrontConfig.setLightStrength(this.lightStrength);
        arcSoftFrontConfig.setIso(this.iso);
        arcSoftFrontConfig.setLux(this.lux);
        arcSoftFrontConfig.setRefocusModeAps(this.refocusModeAps);
        arcSoftFrontConfig.setNegEVImgEnable(this.isNegEVImgEnable);
        arcSoftFrontConfig.setNegevimgWidth(this.negevimgWidth);
        arcSoftFrontConfig.setNegevimgHeight(this.negevimgHeight);
        arcSoftFrontConfig.setMRenderMode(this.mRenderMode);
        arcSoftFrontConfig.setMirrorEnable(this.mirrorEnable);
        arcSoftFrontConfig.setFaceRect(asArcFaceRect());
        arcSoftFrontConfig.setMatteinfo(asArcMatteInfo());
        arcSoftFrontConfig.setDepth(asArcDepth());
        arcSoftFrontConfig.setSegment(asArcSegment());
        arcSoftFrontConfig.setHairMask(asArcHairMask());
        arcSoftFrontConfig.setNegevimg(asArcNegevImg());
        return arcSoftFrontConfig;
    }

    public final fc8 asFrontBlurInitParameter(jt9 jt9) {
        int i;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        fc8 fc8 = new fc8();
        fc8.u = this.blurApertures;
        fc8.i = this.blurStrength;
        fc8.v = this.blurValue;
        Integer num = this.cameraRoll;
        int i12 = 0;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        fc8.x = i;
        fc8.p = asDepth();
        Float f2 = this.fNumber;
        if (f2 != null) {
            f = f2.floatValue();
        } else {
            f = 0.0f;
        }
        fc8.y = f;
        Integer num2 = this.faceCount;
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = 0;
        }
        fc8.g = i2;
        fc8.h = asNotEmptyIntArrays(asFaceRect());
        Integer num3 = this.format;
        if (num3 != null) {
            i3 = num3.intValue();
        } else {
            i3 = 0;
        }
        fc8.f4076a = i3;
        fc8.r = asHairMask();
        Integer num4 = this.height;
        if (num4 != null) {
            i4 = num4.intValue();
        } else {
            i4 = 0;
        }
        fc8.c = i4;
        Integer num5 = this.heightPadding;
        if (num5 != null) {
            i5 = num5.intValue();
        } else {
            i5 = 0;
        }
        fc8.e = i5;
        Boolean bool = this.isNegEVImgEnable;
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = false;
        }
        fc8.n = z;
        Integer num6 = this.iso;
        if (num6 != null) {
            i6 = num6.intValue();
        } else {
            i6 = 0;
        }
        fc8.k = i6;
        fc8.j = this.lightStrength;
        Integer num7 = this.lux;
        if (num7 != null) {
            i7 = num7.intValue();
        } else {
            i7 = 0;
        }
        fc8.l = i7;
        fc8.o = asMatteInfo();
        Integer num8 = this.mirrorEnable;
        if (num8 != null) {
            i8 = num8.intValue();
        } else {
            i8 = 0;
        }
        fc8.w = i8;
        fc8.s = asNegevImg();
        Integer num9 = this.refocusModeAps;
        if (num9 != null) {
            i9 = num9.intValue();
        } else {
            i9 = 0;
        }
        fc8.m = i9;
        Integer num10 = this.rotation;
        if (num10 != null) {
            i10 = num10.intValue();
        } else {
            i10 = 0;
        }
        fc8.f = i10;
        fc8.q = asSegment();
        Integer num11 = this.width;
        if (num11 != null) {
            i11 = num11.intValue();
        } else {
            i11 = 0;
        }
        fc8.b = i11;
        Integer num12 = this.widthPadding;
        if (num12 != null) {
            i12 = num12.intValue();
        }
        fc8.d = i12;
        fc8.t = new q6o(2);
        fc8.z = jt9;
        return fc8;
    }

    public final float component1() {
        return this.version;
    }

    public final Integer component10() {
        return this.startXSrc;
    }

    public final Integer component11() {
        return this.startYSrc;
    }

    public final Integer component12() {
        return this.widthSrc;
    }

    public final Integer component13() {
        return this.heightSrc;
    }

    public final Integer component14() {
        return this.negevimgWidth;
    }

    public final Integer component15() {
        return this.negevimgHeight;
    }

    public final Integer component16() {
        return this.format;
    }

    public final Integer component17() {
        return this.width;
    }

    public final Integer component18() {
        return this.height;
    }

    public final Integer component19() {
        return this.widthPadding;
    }

    public final Integer component2() {
        return this.depthWidth;
    }

    public final Integer component20() {
        return this.heightPadding;
    }

    public final Integer component21() {
        return this.rotation;
    }

    public final Integer component22() {
        return this.faceCount;
    }

    public final int[] component23() {
        return this.faceLeft;
    }

    public final int[] component24() {
        return this.faceTop;
    }

    public final int[] component25() {
        return this.faceWidth;
    }

    public final int[] component26() {
        return this.faceHeight;
    }

    public final Float component27() {
        return this.blurStrength;
    }

    public final Float component28() {
        return this.lightStrength;
    }

    public final Integer component29() {
        return this.iso;
    }

    public final Integer component3() {
        return this.depthHeight;
    }

    public final Integer component30() {
        return this.lux;
    }

    public final Integer component31() {
        return this.refocusModeAps;
    }

    public final Boolean component32() {
        return this.isNegEVImgEnable;
    }

    public final Integer component33() {
        return this.mRenderMode;
    }

    public final float[] component34() {
        return this.blurApertures;
    }

    public final float[] component35() {
        return this.blurValue;
    }

    public final Integer component36() {
        return this.mirrorEnable;
    }

    public final Integer component37() {
        return this.cameraRoll;
    }

    public final Float component38() {
        return this.fNumber;
    }

    public final byte[] component39() {
        return this.negevImgData;
    }

    public final Integer component4() {
        return this.segmentWidth;
    }

    public final byte[] component40() {
        return this.depthImgData;
    }

    public final byte[] component41() {
        return this.hairMaskImgData;
    }

    public final byte[] component42() {
        return this.grayImgData;
    }

    public final byte[] component43() {
        return this.segmentImgData;
    }

    public final Integer component5() {
        return this.segmentHeight;
    }

    public final Integer component6() {
        return this.hairmaskWidth;
    }

    public final Integer component7() {
        return this.hairmaskHeight;
    }

    public final Integer component8() {
        return this.matteinfoWidth;
    }

    public final Integer component9() {
        return this.matteinfoHeight;
    }

    public final CameraFrontConfig copy(float f, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, Integer num13, Integer num14, Integer num15, Integer num16, Integer num17, Integer num18, Integer num19, Integer num20, Integer num21, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, Float f2, Float f3, Integer num22, Integer num23, Integer num24, Boolean bool, Integer num25, float[] fArr, float[] fArr2, Integer num26, Integer num27, Float f4, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        return new CameraFrontConfig(f, num, num2, num3, num4, num5, num6, num7, num8, num9, num10, num11, num12, num13, num14, num15, num16, num17, num18, num19, num20, num21, iArr, iArr2, iArr3, iArr4, f2, f3, num22, num23, num24, bool, num25, fArr, fArr2, num26, num27, f4, bArr, bArr2, bArr3, bArr4, bArr5);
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
        if (!Intrinsics.areEqual(CameraFrontConfig.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.tbluniformeditor.plugins.portraitblur.data.frontblur.CameraFrontConfig");
        CameraFrontConfig cameraFrontConfig = (CameraFrontConfig) obj;
        if (this.version == cameraFrontConfig.version) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !Intrinsics.areEqual(this.depthWidth, cameraFrontConfig.depthWidth) || !Intrinsics.areEqual(this.depthHeight, cameraFrontConfig.depthHeight) || !Intrinsics.areEqual(this.segmentWidth, cameraFrontConfig.segmentWidth) || !Intrinsics.areEqual(this.segmentHeight, cameraFrontConfig.segmentHeight) || !Intrinsics.areEqual(this.hairmaskWidth, cameraFrontConfig.hairmaskWidth) || !Intrinsics.areEqual(this.hairmaskHeight, cameraFrontConfig.hairmaskHeight) || !Intrinsics.areEqual(this.matteinfoWidth, cameraFrontConfig.matteinfoWidth) || !Intrinsics.areEqual(this.matteinfoHeight, cameraFrontConfig.matteinfoHeight) || !Intrinsics.areEqual(this.startXSrc, cameraFrontConfig.startXSrc) || !Intrinsics.areEqual(this.startYSrc, cameraFrontConfig.startYSrc) || !Intrinsics.areEqual(this.widthSrc, cameraFrontConfig.widthSrc) || !Intrinsics.areEqual(this.heightSrc, cameraFrontConfig.heightSrc) || !Intrinsics.areEqual(this.negevimgWidth, cameraFrontConfig.negevimgWidth) || !Intrinsics.areEqual(this.negevimgHeight, cameraFrontConfig.negevimgHeight) || !Intrinsics.areEqual(this.format, cameraFrontConfig.format) || !Intrinsics.areEqual(this.width, cameraFrontConfig.width) || !Intrinsics.areEqual(this.height, cameraFrontConfig.height) || !Intrinsics.areEqual(this.widthPadding, cameraFrontConfig.widthPadding) || !Intrinsics.areEqual(this.heightPadding, cameraFrontConfig.heightPadding) || !Intrinsics.areEqual(this.rotation, cameraFrontConfig.rotation) || !Intrinsics.areEqual(this.faceCount, cameraFrontConfig.faceCount)) {
            return false;
        }
        int[] iArr = this.faceLeft;
        if (iArr != null) {
            int[] iArr2 = cameraFrontConfig.faceLeft;
            if (iArr2 == null || !Arrays.equals(iArr, iArr2)) {
                return false;
            }
        } else if (cameraFrontConfig.faceLeft != null) {
            return false;
        }
        int[] iArr3 = this.faceTop;
        if (iArr3 != null) {
            int[] iArr4 = cameraFrontConfig.faceTop;
            if (iArr4 == null || !Arrays.equals(iArr3, iArr4)) {
                return false;
            }
        } else if (cameraFrontConfig.faceTop != null) {
            return false;
        }
        int[] iArr5 = this.faceWidth;
        if (iArr5 != null) {
            int[] iArr6 = cameraFrontConfig.faceWidth;
            if (iArr6 == null || !Arrays.equals(iArr5, iArr6)) {
                return false;
            }
        } else if (cameraFrontConfig.faceWidth != null) {
            return false;
        }
        int[] iArr7 = this.faceHeight;
        if (iArr7 != null) {
            int[] iArr8 = cameraFrontConfig.faceHeight;
            if (iArr8 == null || !Arrays.equals(iArr7, iArr8)) {
                return false;
            }
        } else if (cameraFrontConfig.faceHeight != null) {
            return false;
        }
        if (!Intrinsics.areEqual(this.blurStrength, cameraFrontConfig.blurStrength) || !Intrinsics.areEqual(this.lightStrength, cameraFrontConfig.lightStrength) || !Intrinsics.areEqual(this.iso, cameraFrontConfig.iso) || !Intrinsics.areEqual(this.lux, cameraFrontConfig.lux) || !Intrinsics.areEqual(this.refocusModeAps, cameraFrontConfig.refocusModeAps) || !Intrinsics.areEqual(this.isNegEVImgEnable, cameraFrontConfig.isNegEVImgEnable) || !Intrinsics.areEqual(this.mRenderMode, cameraFrontConfig.mRenderMode)) {
            return false;
        }
        float[] fArr = this.blurApertures;
        if (fArr != null) {
            float[] fArr2 = cameraFrontConfig.blurApertures;
            if (fArr2 == null || !Arrays.equals(fArr, fArr2)) {
                return false;
            }
        } else if (cameraFrontConfig.blurApertures != null) {
            return false;
        }
        float[] fArr3 = this.blurValue;
        if (fArr3 != null) {
            float[] fArr4 = cameraFrontConfig.blurValue;
            if (fArr4 == null || !Arrays.equals(fArr3, fArr4)) {
                return false;
            }
        } else if (cameraFrontConfig.blurValue != null) {
            return false;
        }
        if (!Intrinsics.areEqual(this.mirrorEnable, cameraFrontConfig.mirrorEnable) || !Intrinsics.areEqual(this.cameraRoll, cameraFrontConfig.cameraRoll) || !Intrinsics.areEqual(this.fNumber, cameraFrontConfig.fNumber)) {
            return false;
        }
        byte[] bArr = this.negevImgData;
        if (bArr != null) {
            byte[] bArr2 = cameraFrontConfig.negevImgData;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (cameraFrontConfig.negevImgData != null) {
            return false;
        }
        byte[] bArr3 = this.depthImgData;
        if (bArr3 != null) {
            byte[] bArr4 = cameraFrontConfig.depthImgData;
            if (bArr4 == null || !Arrays.equals(bArr3, bArr4)) {
                return false;
            }
        } else if (cameraFrontConfig.depthImgData != null) {
            return false;
        }
        byte[] bArr5 = this.hairMaskImgData;
        if (bArr5 != null) {
            byte[] bArr6 = cameraFrontConfig.hairMaskImgData;
            if (bArr6 == null || !Arrays.equals(bArr5, bArr6)) {
                return false;
            }
        } else if (cameraFrontConfig.hairMaskImgData != null) {
            return false;
        }
        byte[] bArr7 = this.grayImgData;
        if (bArr7 != null) {
            byte[] bArr8 = cameraFrontConfig.grayImgData;
            if (bArr8 == null || !Arrays.equals(bArr7, bArr8)) {
                return false;
            }
        } else if (cameraFrontConfig.grayImgData != null) {
            return false;
        }
        byte[] bArr9 = this.segmentImgData;
        if (bArr9 != null) {
            byte[] bArr10 = cameraFrontConfig.segmentImgData;
            if (bArr10 == null || !Arrays.equals(bArr9, bArr10)) {
                return false;
            }
        } else if (cameraFrontConfig.segmentImgData != null) {
            return false;
        }
        return true;
    }

    public final float[] getBlurApertures() {
        return this.blurApertures;
    }

    public final Float getBlurStrength() {
        return this.blurStrength;
    }

    public final float[] getBlurValue() {
        return this.blurValue;
    }

    public final Integer getCameraRoll() {
        return this.cameraRoll;
    }

    public final Integer getDepthHeight() {
        return this.depthHeight;
    }

    public final byte[] getDepthImgData() {
        return this.depthImgData;
    }

    public final Integer getDepthWidth() {
        return this.depthWidth;
    }

    public final Float getFNumber() {
        return this.fNumber;
    }

    public final Integer getFaceCount() {
        return this.faceCount;
    }

    public final int[] getFaceHeight() {
        return this.faceHeight;
    }

    public final int[] getFaceLeft() {
        return this.faceLeft;
    }

    public final int[] getFaceTop() {
        return this.faceTop;
    }

    public final int[] getFaceWidth() {
        return this.faceWidth;
    }

    public final Integer getFormat() {
        return this.format;
    }

    public final byte[] getGrayImgData() {
        return this.grayImgData;
    }

    public final byte[] getHairMaskImgData() {
        return this.hairMaskImgData;
    }

    public final Integer getHairmaskHeight() {
        return this.hairmaskHeight;
    }

    public final Integer getHairmaskWidth() {
        return this.hairmaskWidth;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Integer getHeightPadding() {
        return this.heightPadding;
    }

    public final Integer getHeightSrc() {
        return this.heightSrc;
    }

    public final Integer getIso() {
        return this.iso;
    }

    public final Float getLightStrength() {
        return this.lightStrength;
    }

    public final Integer getLux() {
        return this.lux;
    }

    public final Integer getMRenderMode() {
        return this.mRenderMode;
    }

    public final Integer getMatteinfoHeight() {
        return this.matteinfoHeight;
    }

    public final Integer getMatteinfoWidth() {
        return this.matteinfoWidth;
    }

    public final Integer getMirrorEnable() {
        return this.mirrorEnable;
    }

    public final byte[] getNegevImgData() {
        return this.negevImgData;
    }

    public final Integer getNegevimgHeight() {
        return this.negevimgHeight;
    }

    public final Integer getNegevimgWidth() {
        return this.negevimgWidth;
    }

    public final Integer getRefocusModeAps() {
        return this.refocusModeAps;
    }

    public final Integer getRotation() {
        return this.rotation;
    }

    public final Integer getSegmentHeight() {
        return this.segmentHeight;
    }

    public final byte[] getSegmentImgData() {
        return this.segmentImgData;
    }

    public final Integer getSegmentWidth() {
        return this.segmentWidth;
    }

    public final Integer getStartXSrc() {
        return this.startXSrc;
    }

    public final Integer getStartYSrc() {
        return this.startYSrc;
    }

    public final float getVersion() {
        return this.version;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final Integer getWidthPadding() {
        return this.widthPadding;
    }

    public final Integer getWidthSrc() {
        return this.widthSrc;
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
        int hashCode = Float.hashCode(this.version) * 31;
        Integer num = this.depthWidth;
        int i42 = 0;
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        int i43 = (hashCode + i) * 31;
        Integer num2 = this.depthHeight;
        if (num2 != null) {
            i2 = num2.intValue();
        } else {
            i2 = 0;
        }
        int i44 = (i43 + i2) * 31;
        Integer num3 = this.segmentWidth;
        if (num3 != null) {
            i3 = num3.intValue();
        } else {
            i3 = 0;
        }
        int i45 = (i44 + i3) * 31;
        Integer num4 = this.segmentHeight;
        if (num4 != null) {
            i4 = num4.intValue();
        } else {
            i4 = 0;
        }
        int i46 = (i45 + i4) * 31;
        Integer num5 = this.hairmaskWidth;
        if (num5 != null) {
            i5 = num5.intValue();
        } else {
            i5 = 0;
        }
        int i47 = (i46 + i5) * 31;
        Integer num6 = this.hairmaskHeight;
        if (num6 != null) {
            i6 = num6.intValue();
        } else {
            i6 = 0;
        }
        int i48 = (i47 + i6) * 31;
        Integer num7 = this.matteinfoWidth;
        if (num7 != null) {
            i7 = num7.intValue();
        } else {
            i7 = 0;
        }
        int i49 = (i48 + i7) * 31;
        Integer num8 = this.matteinfoHeight;
        if (num8 != null) {
            i8 = num8.intValue();
        } else {
            i8 = 0;
        }
        int i50 = (i49 + i8) * 31;
        Integer num9 = this.startXSrc;
        if (num9 != null) {
            i9 = num9.intValue();
        } else {
            i9 = 0;
        }
        int i51 = (i50 + i9) * 31;
        Integer num10 = this.startYSrc;
        if (num10 != null) {
            i10 = num10.intValue();
        } else {
            i10 = 0;
        }
        int i52 = (i51 + i10) * 31;
        Integer num11 = this.widthSrc;
        if (num11 != null) {
            i11 = num11.intValue();
        } else {
            i11 = 0;
        }
        int i53 = (i52 + i11) * 31;
        Integer num12 = this.heightSrc;
        if (num12 != null) {
            i12 = num12.intValue();
        } else {
            i12 = 0;
        }
        int i54 = (i53 + i12) * 31;
        Integer num13 = this.negevimgWidth;
        if (num13 != null) {
            i13 = num13.intValue();
        } else {
            i13 = 0;
        }
        int i55 = (i54 + i13) * 31;
        Integer num14 = this.negevimgHeight;
        if (num14 != null) {
            i14 = num14.intValue();
        } else {
            i14 = 0;
        }
        int i56 = (i55 + i14) * 31;
        Integer num15 = this.format;
        if (num15 != null) {
            i15 = num15.intValue();
        } else {
            i15 = 0;
        }
        int i57 = (i56 + i15) * 31;
        Integer num16 = this.width;
        if (num16 != null) {
            i16 = num16.intValue();
        } else {
            i16 = 0;
        }
        int i58 = (i57 + i16) * 31;
        Integer num17 = this.height;
        if (num17 != null) {
            i17 = num17.intValue();
        } else {
            i17 = 0;
        }
        int i59 = (i58 + i17) * 31;
        Integer num18 = this.widthPadding;
        if (num18 != null) {
            i18 = num18.intValue();
        } else {
            i18 = 0;
        }
        int i60 = (i59 + i18) * 31;
        Integer num19 = this.heightPadding;
        if (num19 != null) {
            i19 = num19.intValue();
        } else {
            i19 = 0;
        }
        int i61 = (i60 + i19) * 31;
        Integer num20 = this.rotation;
        if (num20 != null) {
            i20 = num20.intValue();
        } else {
            i20 = 0;
        }
        int i62 = (i61 + i20) * 31;
        Integer num21 = this.faceCount;
        if (num21 != null) {
            i21 = num21.intValue();
        } else {
            i21 = 0;
        }
        int i63 = (i62 + i21) * 31;
        int[] iArr = this.faceLeft;
        if (iArr != null) {
            i22 = Arrays.hashCode(iArr);
        } else {
            i22 = 0;
        }
        int i64 = (i63 + i22) * 31;
        int[] iArr2 = this.faceTop;
        if (iArr2 != null) {
            i23 = Arrays.hashCode(iArr2);
        } else {
            i23 = 0;
        }
        int i65 = (i64 + i23) * 31;
        int[] iArr3 = this.faceWidth;
        if (iArr3 != null) {
            i24 = Arrays.hashCode(iArr3);
        } else {
            i24 = 0;
        }
        int i66 = (i65 + i24) * 31;
        int[] iArr4 = this.faceHeight;
        if (iArr4 != null) {
            i25 = Arrays.hashCode(iArr4);
        } else {
            i25 = 0;
        }
        int i67 = (i66 + i25) * 31;
        Float f = this.blurStrength;
        if (f != null) {
            i26 = f.hashCode();
        } else {
            i26 = 0;
        }
        int i68 = (i67 + i26) * 31;
        Float f2 = this.lightStrength;
        if (f2 != null) {
            i27 = f2.hashCode();
        } else {
            i27 = 0;
        }
        int i69 = (i68 + i27) * 31;
        Integer num22 = this.iso;
        if (num22 != null) {
            i28 = num22.intValue();
        } else {
            i28 = 0;
        }
        int i70 = (i69 + i28) * 31;
        Integer num23 = this.lux;
        if (num23 != null) {
            i29 = num23.intValue();
        } else {
            i29 = 0;
        }
        int i71 = (i70 + i29) * 31;
        Integer num24 = this.refocusModeAps;
        if (num24 != null) {
            i30 = num24.intValue();
        } else {
            i30 = 0;
        }
        int i72 = (i71 + i30) * 31;
        Boolean bool = this.isNegEVImgEnable;
        if (bool != null) {
            i31 = bool.hashCode();
        } else {
            i31 = 0;
        }
        int i73 = (i72 + i31) * 31;
        Integer num25 = this.mRenderMode;
        if (num25 != null) {
            i32 = num25.intValue();
        } else {
            i32 = 0;
        }
        int i74 = (i73 + i32) * 31;
        float[] fArr = this.blurApertures;
        if (fArr != null) {
            i33 = Arrays.hashCode(fArr);
        } else {
            i33 = 0;
        }
        int i75 = (i74 + i33) * 31;
        float[] fArr2 = this.blurValue;
        if (fArr2 != null) {
            i34 = Arrays.hashCode(fArr2);
        } else {
            i34 = 0;
        }
        int i76 = (i75 + i34) * 31;
        Integer num26 = this.mirrorEnable;
        if (num26 != null) {
            i35 = num26.intValue();
        } else {
            i35 = 0;
        }
        int i77 = (i76 + i35) * 31;
        Integer num27 = this.cameraRoll;
        if (num27 != null) {
            i36 = num27.intValue();
        } else {
            i36 = 0;
        }
        int i78 = (i77 + i36) * 31;
        Float f3 = this.fNumber;
        if (f3 != null) {
            i37 = f3.hashCode();
        } else {
            i37 = 0;
        }
        int i79 = (i78 + i37) * 31;
        byte[] bArr = this.negevImgData;
        if (bArr != null) {
            i38 = Arrays.hashCode(bArr);
        } else {
            i38 = 0;
        }
        int i80 = (i79 + i38) * 31;
        byte[] bArr2 = this.depthImgData;
        if (bArr2 != null) {
            i39 = Arrays.hashCode(bArr2);
        } else {
            i39 = 0;
        }
        int i81 = (i80 + i39) * 31;
        byte[] bArr3 = this.hairMaskImgData;
        if (bArr3 != null) {
            i40 = Arrays.hashCode(bArr3);
        } else {
            i40 = 0;
        }
        int i82 = (i81 + i40) * 31;
        byte[] bArr4 = this.grayImgData;
        if (bArr4 != null) {
            i41 = Arrays.hashCode(bArr4);
        } else {
            i41 = 0;
        }
        int i83 = (i82 + i41) * 31;
        byte[] bArr5 = this.segmentImgData;
        if (bArr5 != null) {
            i42 = Arrays.hashCode(bArr5);
        }
        return i83 + i42;
    }

    public final Boolean isNegEVImgEnable() {
        return this.isNegEVImgEnable;
    }

    public final void setBlurStrength(Float f) {
        this.blurStrength = f;
    }

    public final void setDepthImgData(byte[] bArr) {
        this.depthImgData = bArr;
    }

    public final void setGrayImgData(byte[] bArr) {
        this.grayImgData = bArr;
    }

    public final void setHairMaskImgData(byte[] bArr) {
        this.hairMaskImgData = bArr;
    }

    public final void setNegevImgData(byte[] bArr) {
        this.negevImgData = bArr;
    }

    public final void setSegmentImgData(byte[] bArr) {
        this.segmentImgData = bArr;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CameraFrontConfig(version=");
        sb.append(this.version);
        sb.append(", depthWidth=");
        sb.append(this.depthWidth);
        sb.append(", depthHeight=");
        sb.append(this.depthHeight);
        sb.append(", segmentWidth=");
        sb.append(this.segmentWidth);
        sb.append(", segmentHeight=");
        sb.append(this.segmentHeight);
        sb.append(", hairmaskWidth=");
        sb.append(this.hairmaskWidth);
        sb.append(", hairmaskHeight=");
        sb.append(this.hairmaskHeight);
        sb.append(", matteinfoWidth=");
        sb.append(this.matteinfoWidth);
        sb.append(", matteinfoHeight=");
        sb.append(this.matteinfoHeight);
        sb.append(", startXSrc=");
        sb.append(this.startXSrc);
        sb.append(", startYSrc=");
        sb.append(this.startYSrc);
        sb.append(", widthSrc=");
        sb.append(this.widthSrc);
        sb.append(", heightSrc=");
        sb.append(this.heightSrc);
        sb.append(", negevimgWidth=");
        sb.append(this.negevimgWidth);
        sb.append(", negevimgHeight=");
        sb.append(this.negevimgHeight);
        sb.append(", format=");
        sb.append(this.format);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", widthPadding=");
        sb.append(this.widthPadding);
        sb.append(", heightPadding=");
        sb.append(this.heightPadding);
        sb.append(", rotation=");
        sb.append(this.rotation);
        sb.append(", faceCount=");
        sb.append(this.faceCount);
        sb.append(", faceLeft=");
        dl2.b(this.faceLeft, sb, ", faceTop=");
        dl2.b(this.faceTop, sb, ", faceWidth=");
        dl2.b(this.faceWidth, sb, ", faceHeight=");
        dl2.b(this.faceHeight, sb, ", blurStrength=");
        sb.append(this.blurStrength);
        sb.append(", lightStrength=");
        sb.append(this.lightStrength);
        sb.append(", iso=");
        sb.append(this.iso);
        sb.append(", lux=");
        sb.append(this.lux);
        sb.append(", refocusModeAps=");
        sb.append(this.refocusModeAps);
        sb.append(", isNegEVImgEnable=");
        sb.append(this.isNegEVImgEnable);
        sb.append(", mRenderMode=");
        sb.append(this.mRenderMode);
        sb.append(", blurApertures=");
        zd8.a(this.blurApertures, sb, ", blurValue=");
        zd8.a(this.blurValue, sb, ", mirrorEnable=");
        sb.append(this.mirrorEnable);
        sb.append(", cameraRoll=");
        sb.append(this.cameraRoll);
        sb.append(", fNumber=");
        sb.append(this.fNumber);
        sb.append(", negevImgData=");
        tb.b(this.negevImgData, sb, ", depthImgData=");
        tb.b(this.depthImgData, sb, ", hairMaskImgData=");
        tb.b(this.hairMaskImgData, sb, ", grayImgData=");
        tb.b(this.grayImgData, sb, ", segmentImgData=");
        sb.append(Arrays.toString(this.segmentImgData));
        sb.append(')');
        return sb.toString();
    }

    public CameraFrontConfig(float f, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, Integer num13, Integer num14, Integer num15, Integer num16, Integer num17, Integer num18, Integer num19, Integer num20, Integer num21, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, Float f2, Float f3, Integer num22, Integer num23, Integer num24, Boolean bool, Integer num25, float[] fArr, float[] fArr2, Integer num26, Integer num27, Float f4, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.version = f;
        this.depthWidth = num;
        this.depthHeight = num2;
        this.segmentWidth = num3;
        this.segmentHeight = num4;
        this.hairmaskWidth = num5;
        this.hairmaskHeight = num6;
        this.matteinfoWidth = num7;
        this.matteinfoHeight = num8;
        this.startXSrc = num9;
        this.startYSrc = num10;
        this.widthSrc = num11;
        this.heightSrc = num12;
        this.negevimgWidth = num13;
        this.negevimgHeight = num14;
        this.format = num15;
        this.width = num16;
        this.height = num17;
        this.widthPadding = num18;
        this.heightPadding = num19;
        this.rotation = num20;
        this.faceCount = num21;
        this.faceLeft = iArr;
        this.faceTop = iArr2;
        this.faceWidth = iArr3;
        this.faceHeight = iArr4;
        this.blurStrength = f2;
        this.lightStrength = f3;
        this.iso = num22;
        this.lux = num23;
        this.refocusModeAps = num24;
        this.isNegEVImgEnable = bool;
        this.mRenderMode = num25;
        this.blurApertures = fArr;
        this.blurValue = fArr2;
        this.mirrorEnable = num26;
        this.cameraRoll = num27;
        this.fNumber = f4;
        this.negevImgData = bArr;
        this.depthImgData = bArr2;
        this.hairMaskImgData = bArr3;
        this.grayImgData = bArr4;
        this.segmentImgData = bArr5;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ CameraFrontConfig(float r40, java.lang.Integer r41, java.lang.Integer r42, java.lang.Integer r43, java.lang.Integer r44, java.lang.Integer r45, java.lang.Integer r46, java.lang.Integer r47, java.lang.Integer r48, java.lang.Integer r49, java.lang.Integer r50, java.lang.Integer r51, java.lang.Integer r52, java.lang.Integer r53, java.lang.Integer r54, java.lang.Integer r55, java.lang.Integer r56, java.lang.Integer r57, java.lang.Integer r58, java.lang.Integer r59, java.lang.Integer r60, java.lang.Integer r61, int[] r62, int[] r63, int[] r64, int[] r65, java.lang.Float r66, java.lang.Float r67, java.lang.Integer r68, java.lang.Integer r69, java.lang.Integer r70, java.lang.Boolean r71, java.lang.Integer r72, float[] r73, float[] r74, java.lang.Integer r75, java.lang.Integer r76, java.lang.Float r77, byte[] r78, byte[] r79, byte[] r80, byte[] r81, byte[] r82, int r83, int r84, kotlin.jvm.internal.DefaultConstructorMarker r85) {
        /*
        // Method dump skipped, instructions count: 576
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.portraitblur.data.frontblur.CameraFrontConfig.<init>(float, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Integer, int[], int[], int[], int[], java.lang.Float, java.lang.Float, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Boolean, java.lang.Integer, float[], float[], java.lang.Integer, java.lang.Integer, java.lang.Float, byte[], byte[], byte[], byte[], byte[], int, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
