package s_a.s_a.s_a;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: IStdID.java */
/* loaded from: classes3.dex */
public interface s_b extends IInterface {

    /* compiled from: IStdID.java */
    /* loaded from: classes3.dex */
    public static abstract class s_a extends Binder implements s_b {

        /* compiled from: IStdID.java */
        /* renamed from: s_a.s_a.s_a.s_b$s_a$s_a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static class C1080s_a implements s_b {

            /* renamed from: s_a  reason: collision with root package name */
            public IBinder f16401s_a;

            public C1080s_a(IBinder iBinder) {
                this.f16401s_a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f16401s_a;
            }

            @Override // s_a.s_a.s_a.s_b
            public String s_b(String str, String str2, String str3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.oplus.stdid.IStdID");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    this.f16401s_a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public static s_b s_a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.oplus.stdid.IStdID");
            if (queryLocalInterface == null || !(queryLocalInterface instanceof s_b)) {
                return new C1080s_a(iBinder);
            }
            return (s_b) queryLocalInterface;
        }
    }

    String s_b(String str, String str2, String str3);
}
