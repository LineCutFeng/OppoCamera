package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SpecialNames.kt */
@SourceDebugExtension({"SMAP\nSpecialNames.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialNames.kt\norg/jetbrains/kotlin/name/SpecialNames\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
/* loaded from: classes12.dex */
public final class SpecialNames {
    @JvmField
    public static final Name ANONYMOUS;
    @JvmField
    public static final Name ARRAY;
    @JvmField
    public static final Name DEFAULT_NAME_FOR_COMPANION_OBJECT;
    @JvmField
    public static final Name DESTRUCT;
    @JvmField
    public static final Name ENUM_GET_ENTRIES;
    @JvmField
    public static final Name IMPLICIT_SET_PARAMETER;
    @JvmField
    public static final Name INIT;
    public static final SpecialNames INSTANCE = new SpecialNames();
    @JvmField
    public static final Name ITERATOR;
    @JvmField
    public static final Name LOCAL;
    @JvmField
    public static final Name NO_NAME_PROVIDED;
    @JvmField
    public static final Name RECEIVER;
    @JvmField
    public static final Name ROOT_PACKAGE;
    @JvmField
    public static final Name SAFE_IDENTIFIER_FOR_NO_NAME;
    @JvmField
    public static final Name THIS;
    @JvmField
    public static final Name UNARY;
    @JvmField
    public static final Name UNDERSCORE_FOR_UNUSED_VAR;

    static {
        Name special = Name.special("<no name provided>");
        Intrinsics.checkNotNullExpressionValue(special, "special(...)");
        NO_NAME_PROVIDED = special;
        Name special2 = Name.special("<root package>");
        Intrinsics.checkNotNullExpressionValue(special2, "special(...)");
        ROOT_PACKAGE = special2;
        Name identifier = Name.identifier("Companion");
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        DEFAULT_NAME_FOR_COMPANION_OBJECT = identifier;
        Name identifier2 = Name.identifier("no_name_in_PSI_3d19d79d_1ba9_4cd0_b7f5_b46aa3cd5d40");
        Intrinsics.checkNotNullExpressionValue(identifier2, "identifier(...)");
        SAFE_IDENTIFIER_FOR_NO_NAME = identifier2;
        Name special3 = Name.special("<anonymous>");
        Intrinsics.checkNotNullExpressionValue(special3, "special(...)");
        ANONYMOUS = special3;
        Name special4 = Name.special("<unary>");
        Intrinsics.checkNotNullExpressionValue(special4, "special(...)");
        UNARY = special4;
        Name special5 = Name.special("<this>");
        Intrinsics.checkNotNullExpressionValue(special5, "special(...)");
        THIS = special5;
        Name special6 = Name.special("<init>");
        Intrinsics.checkNotNullExpressionValue(special6, "special(...)");
        INIT = special6;
        Name special7 = Name.special("<iterator>");
        Intrinsics.checkNotNullExpressionValue(special7, "special(...)");
        ITERATOR = special7;
        Name special8 = Name.special("<destruct>");
        Intrinsics.checkNotNullExpressionValue(special8, "special(...)");
        DESTRUCT = special8;
        Name special9 = Name.special("<local>");
        Intrinsics.checkNotNullExpressionValue(special9, "special(...)");
        LOCAL = special9;
        Name special10 = Name.special("<unused var>");
        Intrinsics.checkNotNullExpressionValue(special10, "special(...)");
        UNDERSCORE_FOR_UNUSED_VAR = special10;
        Name special11 = Name.special("<set-?>");
        Intrinsics.checkNotNullExpressionValue(special11, "special(...)");
        IMPLICIT_SET_PARAMETER = special11;
        Name special12 = Name.special("<array>");
        Intrinsics.checkNotNullExpressionValue(special12, "special(...)");
        ARRAY = special12;
        Name special13 = Name.special("<receiver>");
        Intrinsics.checkNotNullExpressionValue(special13, "special(...)");
        RECEIVER = special13;
        Name special14 = Name.special("<get-entries>");
        Intrinsics.checkNotNullExpressionValue(special14, "special(...)");
        ENUM_GET_ENTRIES = special14;
    }

    private SpecialNames() {
    }

    @JvmStatic
    public static final Name safeIdentifier(Name name) {
        if (name == null || name.isSpecial()) {
            return SAFE_IDENTIFIER_FOR_NO_NAME;
        }
        return name;
    }

    public final boolean isSafeIdentifier(Name name) {
        boolean z;
        Intrinsics.checkNotNullParameter(name, "name");
        String asString = name.asString();
        Intrinsics.checkNotNullExpressionValue(asString, "asString(...)");
        if (asString.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || name.isSpecial()) {
            return false;
        }
        return true;
    }
}
