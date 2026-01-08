package com.oplus.tbluniformeditor.plugins.ipufilter.bean;

import com.oplus.aiunit.vision.cj0;
import com.oplus.aiunit.vision.m4a;
import com.oplus.tbluniformeditor.plugins.ipufilter.data.Const;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.IPluginArgumentsAccessor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BasicToneSourceImpl.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0014\u0018\u0000 /2\u00020\u0001:\u00020/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b-\u0010.J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010$\u001a\u00020\u001d8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\"\u0010'\u001a\u00020\u001d8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\"\u0010*\u001a\u00020\u001d8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#¨\u00061"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/ipufilter/bean/BasicToneSourceImpl;", "Lcom/oplus/aiunit/vision/m4a;", "Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;", "accessor", "", "parseArguments", "", "toString", "Lcom/oplus/aiunit/vision/m4a$a;", "baseToneInfo", "Lcom/oplus/aiunit/vision/m4a$a;", "getBaseToneInfo", "()Lcom/oplus/aiunit/vision/m4a$a;", "setBaseToneInfo", "(Lcom/oplus/aiunit/vision/m4a$a;)V", "", "vigTable", "[F", "getVigTable", "()[F", "setVigTable", "([F)V", "", "lmtLutTable", "[B", "getLmtLutTable", "()[B", "setLmtLutTable", "([B)V", "", "ditherTableWidth", "I", "getDitherTableWidth", "()I", "setDitherTableWidth", "(I)V", "ditherTableHeight", "getDitherTableHeight", "setDitherTableHeight", "vigTableWidth", "getVigTableWidth", "setVigTableWidth", "vigTableHeight", "getVigTableHeight", "setVigTableHeight", "<init>", "(Lcom/oplus/tbluniformeditor/plugins/pool/export/inst/IPluginArgumentsAccessor;)V", "Companion", "BasicToneInfo", "libipufilterplugin_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class BasicToneSourceImpl implements m4a {
    public static final String BASIC_TONE_KEY_DITHER_TABLE = "basic_tone_key_dither_table";
    public static final String BASIC_TONE_KEY_DITHER_TABLE_HEIGHT = "basic_tone_key_dither_table_height";
    public static final String BASIC_TONE_KEY_DITHER_TABLE_WIDTH = "basic_tone_key_dither_table_width";
    public static final String BASIC_TONE_KEY_DVIG = "basic_tone_key_dvig";
    public static final String BASIC_TONE_KEY_LMT_LUT_TABLE = "basic_tone_key_lmt_lut_table";
    public static final String BASIC_TONE_KEY_MAX_VALUE_IN = "basic_tone_key_max_value_in";
    public static final String BASIC_TONE_KEY_STR = "basic_tone_key_str";
    public static final String BASIC_TONE_KEY_TUNE_LUT_ENABLE = "basic_tone_key_tune_lut_enable";
    public static final String BASIC_TONE_KEY_VERSION = "basic_tone_key_version";
    public static final String BASIC_TONE_KEY_VIG_ENABLE = "basic_tone_key_vig_enable";
    public static final String BASIC_TONE_KEY_VIG_TABLE = "basic_tone_key_vig_table";
    public static final String BASIC_TONE_KEY_VIG_TABLE_HEIGHT = "basic_tone_key_vig_table_height";
    public static final String BASIC_TONE_KEY_VIG_TABLE_WIDTH = "basic_tone_key_vig_table_width";
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "BasicToneSourceImpl";
    private m4a.a baseToneInfo;
    private int ditherTableHeight;
    private int ditherTableWidth;
    private byte[] lmtLutTable;
    private float[] vigTable;
    private int vigTableHeight;
    private int vigTableWidth;

    /* compiled from: BasicToneSourceImpl.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0014\u001a\u00020\u0004\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\u00020\t8\u0016X\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0016X\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\bR\u001a\u0010\u0014\u001a\u00020\u00048\u0016X\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0017\u001a\u00020\u00168\u0016X\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\t8\u0016X\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u001b\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/ipufilter/bean/BasicToneSourceImpl$BasicToneInfo;", "Lcom/oplus/aiunit/vision/m4a$a;", "", "toString", "", "version", Const.IPU_FILTER_RANG_TYPE_DEFAULT, "getVersion", "()F", "", "isVigEnable", "Z", "()Z", "", "ditherTable", "[F", "getDitherTable", "()[F", "str", "getStr", "dvig", "getDvig", "", "maxValueIn", "I", "getMaxValueIn", "()I", "isTuneLutEnable", "<init>", "(FZ[FFFIZ)V", "libipufilterplugin_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes3.dex */
    public static final class BasicToneInfo implements m4a.a {
        private final float[] ditherTable;
        private final float dvig;
        private final boolean isTuneLutEnable;
        private final boolean isVigEnable;
        private final int maxValueIn;
        private final float str;
        private final float version;

        public BasicToneInfo(float f, boolean z, float[] fArr, float f2, float f3, int i, boolean z2) {
            this.version = f;
            this.isVigEnable = z;
            this.ditherTable = fArr;
            this.str = f2;
            this.dvig = f3;
            this.maxValueIn = i;
            this.isTuneLutEnable = z2;
        }

        @Override // com.oplus.aiunit.vision.m4a.a
        public float[] getDitherTable() {
            return this.ditherTable;
        }

        @Override // com.oplus.aiunit.vision.m4a.a
        public float getDvig() {
            return this.dvig;
        }

        public int getMaxValueIn() {
            return this.maxValueIn;
        }

        @Override // com.oplus.aiunit.vision.m4a.a
        public float getStr() {
            return this.str;
        }

        public float getVersion() {
            return this.version;
        }

        @Override // com.oplus.aiunit.vision.m4a.a
        public boolean isTuneLutEnable() {
            return this.isTuneLutEnable;
        }

        @Override // com.oplus.aiunit.vision.m4a.a
        public boolean isVigEnable() {
            return this.isVigEnable;
        }

        public String toString() {
            boolean z;
            StringBuilder sb = new StringBuilder("BasicToneInfo{version=");
            sb.append(getVersion());
            sb.append(", vigEnable=");
            sb.append(isVigEnable());
            sb.append(", has ditherTable=");
            if (getDitherTable() != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(", str=");
            sb.append(getStr());
            sb.append(", dvig=");
            sb.append(getDvig());
            sb.append(", maxValueIn=");
            sb.append(getMaxValueIn());
            sb.append(", tuneLutEnable=");
            sb.append(isTuneLutEnable());
            sb.append('}');
            return sb.toString();
        }
    }

    /* compiled from: BasicToneSourceImpl.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/ipufilter/bean/BasicToneSourceImpl$Companion;", "", "()V", "BASIC_TONE_KEY_DITHER_TABLE", "", "BASIC_TONE_KEY_DITHER_TABLE_HEIGHT", "BASIC_TONE_KEY_DITHER_TABLE_WIDTH", "BASIC_TONE_KEY_DVIG", "BASIC_TONE_KEY_LMT_LUT_TABLE", "BASIC_TONE_KEY_MAX_VALUE_IN", "BASIC_TONE_KEY_STR", "BASIC_TONE_KEY_TUNE_LUT_ENABLE", "BASIC_TONE_KEY_VERSION", "BASIC_TONE_KEY_VIG_ENABLE", "BASIC_TONE_KEY_VIG_TABLE", "BASIC_TONE_KEY_VIG_TABLE_HEIGHT", "BASIC_TONE_KEY_VIG_TABLE_WIDTH", "TAG", "libipufilterplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public BasicToneSourceImpl(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Intrinsics.checkNotNullParameter(iPluginArgumentsAccessor, "accessor");
        parseArguments(iPluginArgumentsAccessor);
    }

    private final void parseArguments(IPluginArgumentsAccessor iPluginArgumentsAccessor) {
        Float f = (Float) iPluginArgumentsAccessor.getArg(BASIC_TONE_KEY_VERSION, Float.valueOf(-1.0f));
        Intrinsics.checkNotNullExpressionValue(f, "version");
        float floatValue = f.floatValue();
        Float valueOf = Float.valueOf(0.0f);
        float[] fArr = null;
        if (floatValue < 0.0f) {
            cj0.f(TAG, "parseArguments version=" + f + ", wont do tone tasks.", null);
            return;
        }
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = (Boolean) iPluginArgumentsAccessor.getArg(BASIC_TONE_KEY_VIG_ENABLE, bool);
        Object arg = iPluginArgumentsAccessor.getArg(BASIC_TONE_KEY_DITHER_TABLE, null);
        if (arg instanceof float[]) {
            fArr = (float[]) arg;
        }
        Float f2 = (Float) iPluginArgumentsAccessor.getArg(BASIC_TONE_KEY_STR, valueOf);
        Float f3 = (Float) iPluginArgumentsAccessor.getArg(BASIC_TONE_KEY_DVIG, valueOf);
        Integer num = (Integer) iPluginArgumentsAccessor.getArg(BASIC_TONE_KEY_MAX_VALUE_IN, 0);
        Boolean bool3 = (Boolean) iPluginArgumentsAccessor.getArg(BASIC_TONE_KEY_TUNE_LUT_ENABLE, bool);
        float floatValue2 = f.floatValue();
        Intrinsics.checkNotNullExpressionValue(bool2, "vigEnable");
        boolean booleanValue = bool2.booleanValue();
        Intrinsics.checkNotNullExpressionValue(f2, "str");
        float floatValue3 = f2.floatValue();
        Intrinsics.checkNotNullExpressionValue(f3, "dvig");
        float floatValue4 = f3.floatValue();
        Intrinsics.checkNotNullExpressionValue(num, "maxValueIn");
        int intValue = num.intValue();
        Intrinsics.checkNotNullExpressionValue(bool3, "tuneLutEnable");
        setBaseToneInfo(new BasicToneInfo(floatValue2, booleanValue, fArr, floatValue3, floatValue4, intValue, bool3.booleanValue()));
        setVigTable((float[]) iPluginArgumentsAccessor.getArg(BASIC_TONE_KEY_VIG_TABLE, new float[0]));
        setLmtLutTable((byte[]) iPluginArgumentsAccessor.getArg(BASIC_TONE_KEY_LMT_LUT_TABLE, new byte[0]));
        Object arg2 = iPluginArgumentsAccessor.getArg(BASIC_TONE_KEY_DITHER_TABLE_WIDTH, 0);
        Intrinsics.checkNotNullExpressionValue(arg2, "accessor.getArg(BASIC_TO…EY_DITHER_TABLE_WIDTH, 0)");
        setDitherTableWidth(((Number) arg2).intValue());
        Object arg3 = iPluginArgumentsAccessor.getArg(BASIC_TONE_KEY_DITHER_TABLE_HEIGHT, 0);
        Intrinsics.checkNotNullExpressionValue(arg3, "accessor.getArg(BASIC_TO…Y_DITHER_TABLE_HEIGHT, 0)");
        setDitherTableHeight(((Number) arg3).intValue());
        Object arg4 = iPluginArgumentsAccessor.getArg(BASIC_TONE_KEY_VIG_TABLE_WIDTH, 0);
        Intrinsics.checkNotNullExpressionValue(arg4, "accessor.getArg(BASIC_TONE_KEY_VIG_TABLE_WIDTH, 0)");
        setVigTableWidth(((Number) arg4).intValue());
        Object arg5 = iPluginArgumentsAccessor.getArg(BASIC_TONE_KEY_VIG_TABLE_HEIGHT, 0);
        Intrinsics.checkNotNullExpressionValue(arg5, "accessor.getArg(BASIC_TO…_KEY_VIG_TABLE_HEIGHT, 0)");
        setVigTableHeight(((Number) arg5).intValue());
    }

    @Override // com.oplus.aiunit.vision.m4a
    public m4a.a getBaseToneInfo() {
        return this.baseToneInfo;
    }

    @Override // com.oplus.aiunit.vision.m4a
    public int getDitherTableHeight() {
        return this.ditherTableHeight;
    }

    @Override // com.oplus.aiunit.vision.m4a
    public int getDitherTableWidth() {
        return this.ditherTableWidth;
    }

    @Override // com.oplus.aiunit.vision.m4a
    public byte[] getLmtLutTable() {
        return this.lmtLutTable;
    }

    @Override // com.oplus.aiunit.vision.m4a
    public float[] getVigTable() {
        return this.vigTable;
    }

    @Override // com.oplus.aiunit.vision.m4a
    public int getVigTableHeight() {
        return this.vigTableHeight;
    }

    @Override // com.oplus.aiunit.vision.m4a
    public int getVigTableWidth() {
        return this.vigTableWidth;
    }

    public void setBaseToneInfo(m4a.a aVar) {
        this.baseToneInfo = aVar;
    }

    public void setDitherTableHeight(int i) {
        this.ditherTableHeight = i;
    }

    public void setDitherTableWidth(int i) {
        this.ditherTableWidth = i;
    }

    public void setLmtLutTable(byte[] bArr) {
        this.lmtLutTable = bArr;
    }

    public void setVigTable(float[] fArr) {
        this.vigTable = fArr;
    }

    public void setVigTableHeight(int i) {
        this.vigTableHeight = i;
    }

    public void setVigTableWidth(int i) {
        this.vigTableWidth = i;
    }

    public String toString() {
        return "BasicToneSourceImpl{baseToneInfo=" + getBaseToneInfo() + ", vigTable=" + getVigTable() + ", lmtLutTable=" + getLmtLutTable() + ", ditherTableWidth=" + getDitherTableWidth() + ", ditherTableHeight=" + getDitherTableHeight() + ", vigTableWidth=" + getVigTableWidth() + ", vigTableHeight=" + getVigTableHeight() + '}';
    }
}
