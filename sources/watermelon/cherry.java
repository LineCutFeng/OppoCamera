package watermelon;

import kotlin.enums.EnumEntriesKt;

/* compiled from: SdkLogger.kt */
/* loaded from: classes3.dex */
public interface cherry {

    /* compiled from: SdkLogger.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes3.dex */
    public static final class carambola extends Enum<carambola> {

        /* renamed from: carambola  reason: collision with root package name */
        public static final carambola f16403carambola;

        /* renamed from: cherry  reason: collision with root package name */
        public static final carambola f16404cherry;
        public static final carambola grapefruit;
        public static final /* synthetic */ carambola[] lime;

        /* renamed from: watermelon  reason: collision with root package name */
        public static final carambola f16405watermelon;

        static {
            carambola carambola2 = new carambola(0, "DEBUG");
            f16403carambola = carambola2;
            carambola carambola3 = new carambola(1, "INFO");
            f16404cherry = carambola3;
            carambola carambola4 = new carambola(2, "WARNING");
            f16405watermelon = carambola4;
            carambola carambola5 = new carambola(3, "ERROR");
            grapefruit = carambola5;
            carambola[] carambolaArr = {carambola2, carambola3, carambola4, carambola5};
            lime = carambolaArr;
            EnumEntriesKt.enumEntries(carambolaArr);
        }

        public carambola(int i, String str) {
        }

        public static carambola valueOf(String str) {
            return (carambola) Enum.valueOf(carambola.class, str);
        }

        public static carambola[] values() {
            return (carambola[]) lime.clone();
        }
    }
}
