package com.oplus.gallery.photoeditor.editingvvm.mosaic.effect;

import com.oplus.aiunit.vision.it1;
import com.oplus.aiunit.vision.x4d;
import com.oplus.aiunit.vision.y4d;
import com.oplus.aiunit.vision.yde;
import com.oplus.aiunit.vision.z4d;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus;
import com.oplus.tbluniformeditor.plugins.mosaic.Consts;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: MosaicRecord.kt */
/* loaded from: classes10.dex */
public final class ManualMosaicRecord extends x4d {
    public static final /* synthetic */ KProperty<Object>[] u = {it1.a(ManualMosaicRecord.class, "resetContext", "getResetContext()Z", 0), it1.a(ManualMosaicRecord.class, "pixelSize", "getPixelSize()F", 0), it1.a(ManualMosaicRecord.class, "dotSize", "getDotSize()F", 0), it1.a(ManualMosaicRecord.class, "blurLevel", "getBlurLevel()F", 0), it1.a(ManualMosaicRecord.class, "paintSize", "getPaintSize()F", 0), it1.a(ManualMosaicRecord.class, "brushStyle", "getBrushStyle()Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/data/MosaicStatus$BrushStyle;", 0), it1.a(ManualMosaicRecord.class, "paintPoints", "getPaintPoints()Ljava/util/List;", 0), it1.a(ManualMosaicRecord.class, "paintPointsSize", "getPaintPointsSize()I", 0), it1.a(ManualMosaicRecord.class, "paintPointsOffset", "getPaintPointsOffset()I", 0), it1.a(ManualMosaicRecord.class, "touchStage", "getTouchStage()Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/effect/ManualMosaicRecord$TouchStage;", 0)};
    public final z4d l;
    public final z4d m;
    public final z4d n;
    public final z4d o;
    public final z4d k = y4d.a(this, Boolean.FALSE, Consts.KEY_RESET_CONTEXT, null, 4);
    public final z4d p = y4d.a(this, MosaicStatus.BrushStyle.Pixel, null, a.INSTANCE, 2);
    public final z4d q = y4d.a(this, CollectionsKt.emptyList(), Consts.KEY_PAINT_POINTS, null, 4);
    public final z4d r = y4d.a(this, 0, Consts.KEY_PAINT_POINTS_SIZE, null, 4);
    public final z4d s = y4d.a(this, 0, Consts.KEY_PAINT_POINTS_OFFSET, null, 4);
    public final z4d t = y4d.a(this, TouchStage.None, null, b.INSTANCE, 2);

    /* compiled from: MosaicRecord.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/effect/ManualMosaicRecord$TouchStage;", "", "cmd", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getCmd", "()Ljava/lang/String;", "None", "Down", "Move", "Up", "Combine", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class TouchStage extends Enum<TouchStage> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TouchStage[] $VALUES;
        private final String cmd;
        public static final TouchStage None = new TouchStage("None", 0, "");
        public static final TouchStage Down = new TouchStage("Down", 1, Consts.CMD_MOSAIC_DOWN);
        public static final TouchStage Move = new TouchStage("Move", 2, Consts.CMD_MOSAIC_MOVE);
        public static final TouchStage Up = new TouchStage("Up", 3, Consts.CMD_MOSAIC_UP);
        public static final TouchStage Combine = new TouchStage("Combine", 4, Consts.CMD_MOSAIC_MANUAL_MOSAIC);

        private static final /* synthetic */ TouchStage[] $values() {
            return new TouchStage[]{None, Down, Move, Up, Combine};
        }

        static {
            TouchStage[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private TouchStage(String str, int i, String str2) {
            this.cmd = str2;
        }

        public static EnumEntries<TouchStage> getEntries() {
            return $ENTRIES;
        }

        public static TouchStage valueOf(String str) {
            return (TouchStage) Enum.valueOf(TouchStage.class, str);
        }

        public static TouchStage[] values() {
            return (TouchStage[]) $VALUES.clone();
        }

        public final String getCmd() {
            return this.cmd;
        }
    }

    /* compiled from: MosaicRecord.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function2<Map<String, Object>, TouchStage, Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(2);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, Object> map, TouchStage touchStage) {
            invoke(map, touchStage);
            return Unit.INSTANCE;
        }

        public final void invoke(Map<String, Object> map, TouchStage touchStage) {
            Intrinsics.checkNotNullParameter(map, Constants.MessagerConstants.ARGS_KEY);
            Intrinsics.checkNotNullParameter(touchStage, "newValue");
            map.put(com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants.GLOBAL_KEY_EXECUTE_COMMAND, touchStage.getCmd());
            String cmd = touchStage.getCmd();
            switch (cmd.hashCode()) {
                case -1569866530:
                    if (cmd.equals(Consts.CMD_MOSAIC_MANUAL_MOSAIC)) {
                        map.put("should_cached_for_user", Boolean.TRUE);
                        return;
                    }
                    return;
                case -1356943424:
                    if (cmd.equals(Consts.CMD_MOSAIC_UP)) {
                        map.put("should_cached_for_user", Boolean.TRUE);
                        return;
                    }
                    return;
                case 1646923911:
                    if (cmd.equals(Consts.CMD_MOSAIC_DOWN)) {
                        map.put("should_cached_for_user", Boolean.FALSE);
                        return;
                    }
                    return;
                case 1647191990:
                    if (cmd.equals(Consts.CMD_MOSAIC_MOVE)) {
                        map.put("should_cached_for_user", Boolean.FALSE);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    public ManualMosaicRecord() {
        Float valueOf = Float.valueOf(0.0f);
        this.l = y4d.a(this, valueOf, Consts.KEY_PIXEL_SIZE, null, 4);
        this.m = y4d.a(this, valueOf, Consts.KEY_DOT_SIZE, null, 4);
        this.n = y4d.a(this, valueOf, Consts.KEY_BLUR_LEVEL, null, 4);
        this.o = y4d.a(this, valueOf, Consts.KEY_PAINT_SIZE, null, 4);
    }

    @Override // com.oplus.aiunit.vision.yde
    public final boolean k(yde yde) {
        Intrinsics.checkNotNullParameter(yde, "record");
        if (!(yde instanceof ManualMosaicRecord)) {
            return false;
        }
        if (!Intrinsics.areEqual(d().get(com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants.GLOBAL_KEY_EXECUTE_COMMAND), Consts.CMD_MOSAIC_MANUAL_MOSAIC)) {
            return Intrinsics.areEqual(e(), yde.e());
        }
        if (!Intrinsics.areEqual(e(), yde.e()) || Intrinsics.areEqual(yde.d().get(com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants.GLOBAL_KEY_EXECUTE_COMMAND), Consts.CMD_MOSAIC_DOWN)) {
            return false;
        }
        return true;
    }

    public final void o(int i) {
        this.s.setValue(this, u[8], Integer.valueOf(i));
    }

    public final void p(int i) {
        this.r.setValue(this, u[7], Integer.valueOf(i));
    }

    public final void q(TouchStage touchStage) {
        Intrinsics.checkNotNullParameter(touchStage, "<set-?>");
        this.t.setValue(this, u[9], touchStage);
    }

    /* compiled from: MosaicRecord.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function2<Map<String, Object>, MosaicStatus.BrushStyle, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(2);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:9:0x001c, code lost:
            if (r1 != 4) goto L_0x0021;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(java.util.Map<java.lang.String, java.lang.Object> r2, com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.BrushStyle r3) {
            /*
                r1 = this;
                java.lang.String r1 = "args"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
                java.lang.String r1 = "newValue"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r1)
                int[] r1 = com.oplus.aiunit.vision.y4d.a.f12401a
                int r3 = r3.ordinal()
                r1 = r1[r3]
                r3 = 1
                if (r1 == r3) goto L_0x0021
                r0 = 2
                if (r1 == r0) goto L_0x001f
                r3 = 3
                if (r1 == r3) goto L_0x0022
                r0 = 4
                if (r1 == r0) goto L_0x001f
                goto L_0x0021
            L_0x001f:
                r0 = r3
                goto L_0x0022
            L_0x0021:
                r0 = 0
            L_0x0022:
                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                java.lang.String r3 = "key_paint_type"
                r2.put(r3, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.mosaic.effect.ManualMosaicRecord.a.invoke(java.util.Map, com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus$BrushStyle):void");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Map<String, Object> map, MosaicStatus.BrushStyle brushStyle) {
            invoke(map, brushStyle);
            return Unit.INSTANCE;
        }
    }
}
