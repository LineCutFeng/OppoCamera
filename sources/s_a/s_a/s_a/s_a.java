package s_a.s_a.s_a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.oplus.aiunit.vision.ugo;

/* compiled from: IOID.java */
/* loaded from: classes3.dex */
public interface s_a extends IInterface {

    /* compiled from: IOID.java */
    /* renamed from: s_a.s_a.s_a.s_a$s_a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static abstract class AbstractBinderC1078s_a extends Binder implements s_a {

        /* renamed from: s_a  reason: collision with root package name */
        public static final String f16399s_a = ugo.b("Y29tLmhleXRhcC5vcGVuaWQuSU9wZW5JRA==");

        /* compiled from: IOID.java */
        /* renamed from: s_a.s_a.s_a.s_a$s_a$s_a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static class C1079s_a implements s_a {

            /* renamed from: s_a  reason: collision with root package name */
            public IBinder f16400s_a;

            public C1079s_a(IBinder iBinder) {
                this.f16400s_a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f16400s_a;
            }

            @Override // s_a.s_a.s_a.s_a
            public String s_a(String str, String str2, String str3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(AbstractBinderC1078s_a.f16399s_a);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    this.f16400s_a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static s_a s_a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(f16399s_a);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof s_a)) {
                return new C1079s_a(iBinder);
            }
            return (s_a) queryLocalInterface;
        }
    }

    String s_a(String str, String str2, String str3);
}
