package org.apache.commons.io;

import com.oplus.aiunit.vision.lda;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.apache.commons.io.IOCase;

/* loaded from: classes3.dex */
public enum IOCase {
    SENSITIVE("Sensitive", true),
    INSENSITIVE("Insensitive", false),
    SYSTEM("System", FileSystem.getCurrent().isCaseSensitive());
    
    private static final long serialVersionUID = -6343169151696340687L;
    private final String name;
    private final transient boolean sensitive;

    IOCase(String str, boolean z) {
        this.name = str;
        this.sensitive = z;
    }

    public static IOCase forName(String str) {
        return (IOCase) Stream.of((Object[]) values()).filter(new Predicate(str) { // from class: com.oplus.aiunit.vision.pea

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f8468a;

            {
                this.f8468a = r1;
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return IOCase.lambda$forName$0(this.f8468a, (IOCase) obj);
            }
        }).findFirst().orElseThrow(new Supplier(str) { // from class: com.oplus.aiunit.vision.qea

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f8947a;

            {
                this.f8947a = r1;
            }

            @Override // java.util.function.Supplier
            public final Object get() {
                return IOCase.lambda$forName$1(this.f8947a);
            }
        });
    }

    public static boolean isCaseSensitive(IOCase iOCase) {
        return iOCase != null && iOCase.isCaseSensitive();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$forName$0(String str, IOCase iOCase) {
        return iOCase.getName().equals(str);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException lambda$forName$1(String str) {
        return new IllegalArgumentException(lda.b("Illegal IOCase name: ", str));
    }

    private Object readResolve() {
        return forName(this.name);
    }

    public static IOCase value(IOCase iOCase, IOCase iOCase2) {
        if (iOCase != null) {
            return iOCase;
        }
        return iOCase2;
    }

    public int checkCompareTo(String str, String str2) {
        Objects.requireNonNull(str, "str1");
        Objects.requireNonNull(str2, "str2");
        if (this.sensitive) {
            return str.compareTo(str2);
        }
        return str.compareToIgnoreCase(str2);
    }

    public boolean checkEndsWith(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        int length = str2.length();
        return str.regionMatches(!this.sensitive, str.length() - length, str2, 0, length);
    }

    public boolean checkEquals(String str, String str2) {
        if (str == str2 || (str != null && (!this.sensitive ? str.equalsIgnoreCase(str2) : str.equals(str2)))) {
            return true;
        }
        return false;
    }

    public int checkIndexOf(String str, int i, String str2) {
        int length;
        if (str == null || str2 == null || (length = str.length() - str2.length()) < i) {
            return -1;
        }
        while (i <= length) {
            if (checkRegionMatches(str, i, str2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public boolean checkRegionMatches(String str, int i, String str2) {
        if (str == null || str2 == null || !str.regionMatches(!this.sensitive, i, str2, 0, str2.length())) {
            return false;
        }
        return true;
    }

    public boolean checkStartsWith(String str, String str2) {
        if (str == null || str2 == null || !str.regionMatches(!this.sensitive, 0, str2, 0, str2.length())) {
            return false;
        }
        return true;
    }

    public String getName() {
        return this.name;
    }

    @Override // java.lang.Enum, java.lang.Object
    public String toString() {
        return this.name;
    }

    public boolean isCaseSensitive() {
        return this.sensitive;
    }
}
