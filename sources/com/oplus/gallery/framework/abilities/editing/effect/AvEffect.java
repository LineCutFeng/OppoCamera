package com.oplus.gallery.framework.abilities.editing.effect;

import com.meicam.sdk.NvsFxDescription;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AvEffect.kt */
/* loaded from: classes9.dex */
public abstract class AvEffect {

    /* compiled from: AvEffect.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/framework/abilities/editing/effect/AvEffect$ArgumentType;", "", "(Ljava/lang/String;I)V", NvsFxDescription.ParamInfoObject.PARAM_TYPE_STRING, NvsFxDescription.ParamInfoObject.PARAM_TYPE_BOOL, NvsFxDescription.ParamInfoObject.PARAM_TYPE_INT, NvsFxDescription.ParamInfoObject.PARAM_TYPE_FLOAT, "UNKNOWN", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class ArgumentType extends Enum<ArgumentType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ArgumentType[] $VALUES;
        public static final ArgumentType STRING = new ArgumentType(NvsFxDescription.ParamInfoObject.PARAM_TYPE_STRING, 0);
        public static final ArgumentType BOOL = new ArgumentType(NvsFxDescription.ParamInfoObject.PARAM_TYPE_BOOL, 1);
        public static final ArgumentType INT = new ArgumentType(NvsFxDescription.ParamInfoObject.PARAM_TYPE_INT, 2);
        public static final ArgumentType FLOAT = new ArgumentType(NvsFxDescription.ParamInfoObject.PARAM_TYPE_FLOAT, 3);
        public static final ArgumentType UNKNOWN = new ArgumentType("UNKNOWN", 4);

        private static final /* synthetic */ ArgumentType[] $values() {
            return new ArgumentType[]{STRING, BOOL, INT, FLOAT, UNKNOWN};
        }

        static {
            ArgumentType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ArgumentType(String str, int i) {
        }

        public static EnumEntries<ArgumentType> getEntries() {
            return $ENTRIES;
        }

        public static ArgumentType valueOf(String str) {
            return (ArgumentType) Enum.valueOf(ArgumentType.class, str);
        }

        public static ArgumentType[] values() {
            return (ArgumentType[]) $VALUES.clone();
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class a extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final a f14092a = new a();
        public static final String b = "AILogoEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class a0 extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final a0 f14093a = new a0();
        public static final String b = "OliveVideoEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class b extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final b f14094a = new b();
        public static final String b = "AISceneryEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class b0 extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final b0 f14095a = new b0();
        public static final String b = "PmStickerEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class c extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final c f14096a = new c();
        public static final String b = "AdjustEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class c0 extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final c0 f14097a = new c0();
        public static final String b = "PortraitBlurEffect";
        public static final boolean c = true;

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final boolean a() {
            return c;
        }

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class d extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final d f14098a = new d();
        public static final String b = "AiBestTakeEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class d0 extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final d0 f14099a = new d0();
        public static final String b = "RepairEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class e extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final e f14100a = new e();
        public static final String b = "AiCompositionEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class e0 extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final e0 f14101a = new e0();
        public static final String b = "SlowMotionEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class f extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final f f14102a = new f();
        public static final String b = "AiDeFogEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class f0 extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final f0 f14103a = new f0();
        public static final String b = "StickerEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class g extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final g f14104a = new g();
        public static final String b = "AiEliminateEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class g0 extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final g0 f14105a = new g0();
        public static final String b = "TextEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class h extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final h f14106a = new h();
        public static final String b = "AiGraffitiEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class h0 extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final h0 f14107a = new h0();
        public static final String b = "TextureBlendEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class i extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final i f14108a = new i();
        public static final String b = "AiLightingEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class i0 extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final i0 f14109a = new i0();
        public static final String b = "TransformCpuEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class j extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final j f14110a = new j();
        public static final String b = "AiRepairEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class j0 extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final j0 f14111a = new j0();
        public static final String b = "TransformEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class k extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final k f14112a = new k();
        public static final String b = "AiEditPictureEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class k0 extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final k0 f14113a = new k0();
        public static final String b = "WaterMarkEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class l extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final l f14114a = new l();
        public static final String b = "AiWatermarkEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class m extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final m f14115a = new m();
        public static final String b = "AihdEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class n {

        /* renamed from: a  reason: collision with root package name */
        public final String f14116a;
        public final String b;
        public final ArgumentType c;
        public final String d;

        public n(String str, String str2, ArgumentType argumentType, String str3) {
            Intrinsics.checkNotNullParameter(str, "name");
            Intrinsics.checkNotNullParameter(str2, "handle");
            Intrinsics.checkNotNullParameter(argumentType, "type");
            Intrinsics.checkNotNullParameter(str3, "extras");
            this.f14116a = str;
            this.b = str2;
            this.c = argumentType;
            this.d = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof n)) {
                return false;
            }
            n nVar = (n) obj;
            if (Intrinsics.areEqual(this.f14116a, nVar.f14116a) && Intrinsics.areEqual(this.b, nVar.b) && this.c == nVar.c && Intrinsics.areEqual(this.d, nVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int b = nl.b(this.b, this.f14116a.hashCode() * 31, 31);
            return this.d.hashCode() + ((this.c.hashCode() + b) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Argument(name=");
            sb.append(this.f14116a);
            sb.append(", handle=");
            sb.append(this.b);
            sb.append(", type=");
            sb.append(this.c);
            sb.append(", extras=");
            return q15.a(sb, this.d, ')');
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class o extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final o f14117a = new o();
        public static final String b = "BeautyEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class p extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final p f14118a = new p();
        public static final String b = "BlurEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class q extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final q f14119a = new q();
        public static final String b = "BorderEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class r {
        public static AvEffect a(String str) {
            Intrinsics.checkNotNullParameter(str, "effectName");
            switch (str.hashCode()) {
                case -2142820827:
                    if (str.equals("AiLightingEffect")) {
                        return i.f14108a;
                    }
                    break;
                case -2076080131:
                    if (str.equals("TransformEffect")) {
                        return j0.f14111a;
                    }
                    break;
                case -1977608077:
                    if (str.equals("AiCompositionEffect")) {
                        return e.f14100a;
                    }
                    break;
                case -1891970195:
                    if (str.equals("TransformCpuEffect")) {
                        return i0.f14109a;
                    }
                    break;
                case -1810085459:
                    if (str.equals("AiWatermarkEffect")) {
                        return l.f14114a;
                    }
                    break;
                case -1716434415:
                    if (str.equals("PmStickerEffect")) {
                        return b0.f14095a;
                    }
                    break;
                case -1685602995:
                    if (str.equals("BeautyEffect")) {
                        return o.f14117a;
                    }
                    break;
                case -1639134166:
                    if (str.equals("DoodleEffect")) {
                        return s.f14120a;
                    }
                    break;
                case -1633059103:
                    if (str.equals("AiGraffitiEffect")) {
                        return h.f14106a;
                    }
                    break;
                case -1427368655:
                    if (str.equals("OliveVideoEffect")) {
                        return a0.f14093a;
                    }
                    break;
                case -863735490:
                    if (str.equals("TextEffect")) {
                        return g0.f14105a;
                    }
                    break;
                case -575048453:
                    if (str.equals("ImageQualityEnhanceEffect")) {
                        return u.f14122a;
                    }
                    break;
                case -392266850:
                    if (str.equals("RepairEffect")) {
                        return d0.f14099a;
                    }
                    break;
                case -294944239:
                    if (str.equals("OliveImageEffect")) {
                        return z.f14127a;
                    }
                    break;
                case -106371769:
                    if (str.equals("TextureBlendEffect")) {
                        return h0.f14107a;
                    }
                    break;
                case -27204858:
                    if (str.equals("AiDeFogEffect")) {
                        return f.f14102a;
                    }
                    break;
                case 184076053:
                    if (str.equals("WaterMarkEffect")) {
                        return k0.f14113a;
                    }
                    break;
                case 197757176:
                    if (str.equals("BlurEffect")) {
                        return p.f14118a;
                    }
                    break;
                case 363616230:
                    if (str.equals("AiRepairEffect")) {
                        return j.f14110a;
                    }
                    break;
                case 623249952:
                    if (str.equals("AdjustEffect")) {
                        return c.f14096a;
                    }
                    break;
                case 799819253:
                    if (str.equals("AihdEffect")) {
                        return m.f14115a;
                    }
                    break;
                case 827292403:
                    if (str.equals("PortraitBlurEffect")) {
                        return c0.f14097a;
                    }
                    break;
                case 1020198621:
                    if (str.equals("AiEditPictureEffect")) {
                        return k.f14112a;
                    }
                    break;
                case 1069448427:
                    if (str.equals("AiEliminateEffect")) {
                        return g.f14104a;
                    }
                    break;
                case 1087142150:
                    if (str.equals("MagicEliminateEffect")) {
                        return w.f14124a;
                    }
                    break;
                case 1146002685:
                    if (str.equals("BorderEffect")) {
                        return q.f14119a;
                    }
                    break;
                case 1450448603:
                    if (str.equals("MosaicEffect")) {
                        return x.f14125a;
                    }
                    break;
                case 1504787726:
                    if (str.equals("StickerEffect")) {
                        return f0.f14103a;
                    }
                    break;
                case 1875120484:
                    if (str.equals("AILogoEffect")) {
                        return a.f14092a;
                    }
                    break;
                case 1883720521:
                    if (str.equals("FilterEffect")) {
                        return t.f14121a;
                    }
                    break;
                case 2021003242:
                    if (str.equals("ImageReplaceEffect")) {
                        return v.f14123a;
                    }
                    break;
                case 2056198140:
                    if (str.equals("AISceneryEffect")) {
                        return b.f14094a;
                    }
                    break;
                case 2063257000:
                    if (str.equals("SlowMotionEffect")) {
                        return e0.f14101a;
                    }
                    break;
                case 2111550564:
                    if (str.equals("AiBestTakeEffect")) {
                        return d.f14098a;
                    }
                    break;
            }
            return null;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class s extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final s f14120a = new s();
        public static final String b = "DoodleEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class t extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final t f14121a = new t();
        public static final String b = "FilterEffect";
        public static final boolean c = true;

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final boolean c() {
            return c;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class u extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final u f14122a = new u();
        public static final String b = "ImageQualityEnhanceEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class v extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final v f14123a = new v();
        public static final String b = "ImageReplaceEffect";
        public static final boolean c = true;

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final boolean a() {
            return c;
        }

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class w extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final w f14124a = new w();
        public static final String b = "MagicEliminateEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class x extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final x f14125a = new x();
        public static final String b = "MosaicEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class y extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final y f14126a = new y();
        public static final String b = "OliveEffect";

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    /* compiled from: AvEffect.kt */
    /* loaded from: classes9.dex */
    public static final class z extends AvEffect {

        /* renamed from: a  reason: collision with root package name */
        public static final z f14127a = new z();
        public static final String b = "OliveImageEffect";
        public static final boolean c = true;

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final boolean a() {
            return c;
        }

        @Override // com.oplus.gallery.framework.abilities.editing.effect.AvEffect
        public final String b() {
            return b;
        }
    }

    public boolean a() {
        return false;
    }

    public abstract String b();

    public boolean c() {
        return false;
    }

    public final String toString() {
        return "AvEffect(name='" + b() + "')";
    }
}
