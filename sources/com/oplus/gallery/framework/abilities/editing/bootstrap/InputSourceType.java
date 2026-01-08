package com.oplus.gallery.framework.abilities.editing.bootstrap;

import com.oplus.aiunit.vision.yxh;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: IAlgoConst.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/framework/abilities/editing/bootstrap/InputSourceType;", "", "", "typeName", "Ljava/lang/String;", "getTypeName", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", com.baidu.mapauto.auth.net.a.b, "CPU", "GPU", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class InputSourceType extends Enum<InputSourceType> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InputSourceType[] $VALUES;
    private final String typeName;
    public static final InputSourceType CPU = new InputSourceType("CPU", 0, "CPU");
    public static final InputSourceType GPU = new InputSourceType("GPU", 1, "GPU");
    public static final a Companion = new a();

    /* compiled from: IAlgoConst.kt */
    @SourceDebugExtension({"SMAP\nIAlgoConst.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IAlgoConst.kt\ncom/oplus/gallery/framework/abilities/editing/bootstrap/InputSourceType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1#2:128\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class a {

        /* compiled from: IAlgoConst.kt */
        /* renamed from: com.oplus.gallery.framework.abilities.editing.bootstrap.InputSourceType$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0787a extends Lambda implements Function1<InputSourceType, CharSequence> {
            public static final C0787a INSTANCE = new C0787a();

            public C0787a() {
                super(1);
            }

            public final CharSequence invoke(InputSourceType inputSourceType) {
                Intrinsics.checkNotNullParameter(inputSourceType, "it");
                return inputSourceType.getTypeName();
            }
        }

        @JvmStatic
        public static InputSourceType a(String str) {
            Object obj;
            Intrinsics.checkNotNullParameter(str, "sourceTypeName");
            Iterator<E> it = InputSourceType.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (StringsKt__StringsJVMKt.equals(((InputSourceType) obj).getTypeName(), str, true)) {
                    break;
                }
            }
            InputSourceType inputSourceType = (InputSourceType) obj;
            if (inputSourceType != null) {
                return inputSourceType;
            }
            StringBuilder a2 = yxh.a("Invalid value: ", str, ". Valid values are: ");
            a2.append(CollectionsKt___CollectionsKt.joinToString$default(InputSourceType.getEntries(), null, null, null, 0, null, C0787a.INSTANCE, 31, null));
            throw new IllegalArgumentException(a2.toString());
        }
    }

    private static final /* synthetic */ InputSourceType[] $values() {
        return new InputSourceType[]{CPU, GPU};
    }

    static {
        InputSourceType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private InputSourceType(String str, int i, String str2) {
        this.typeName = str2;
    }

    @JvmStatic
    public static final InputSourceType fromValue(String str) {
        Companion.getClass();
        return a.a(str);
    }

    public static EnumEntries<InputSourceType> getEntries() {
        return $ENTRIES;
    }

    public static InputSourceType valueOf(String str) {
        return (InputSourceType) Enum.valueOf(InputSourceType.class, str);
    }

    public static InputSourceType[] values() {
        return (InputSourceType[]) $VALUES.clone();
    }

    public final String getTypeName() {
        return this.typeName;
    }
}
