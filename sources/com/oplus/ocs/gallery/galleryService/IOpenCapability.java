package com.oplus.ocs.gallery.galleryService;

import android.graphics.Bitmap;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.oplus.aiunit.vision.iga;
import com.oplus.aiunit.vision.jga;
import com.oplus.aiunit.vision.kga;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

/* loaded from: classes11.dex */
public interface IOpenCapability extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.ocs.gallery.galleryService.IOpenCapability";

    /* loaded from: classes11.dex */
    public static class Default implements IOpenCapability {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
        public List<MediaItemBean> getAlbumDetail(Map<String, String> map) {
            return null;
        }

        @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
        public List<AlbumBean> getAlbums(Map<String, String> map) {
            return null;
        }

        @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
        public List<RecommendAlbumBean> getRecommendAlbums() {
            return null;
        }

        @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
        public Bitmap getThumbnail(int i, String str, long j, int i2, int i3, OptionsParcelable optionsParcelable) {
            return null;
        }

        @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
        public List<VirtualAlbumBean> getVirtualAlbums(Map<String, String> map) {
            return null;
        }

        @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
        public int isSupportQuery() {
            return 0;
        }
    }

    /* loaded from: classes11.dex */
    public static class a {
        public static void a(Parcel parcel, List list) {
            if (list == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = list.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                b(parcel, (Parcelable) list.get(i), 1);
            }
        }

        public static <T extends Parcelable> void b(Parcel parcel, T t, int i) {
            if (t != null) {
                parcel.writeInt(1);
                t.writeToParcel(parcel, i);
                return;
            }
            parcel.writeInt(0);
        }
    }

    List<MediaItemBean> getAlbumDetail(Map<String, String> map);

    List<AlbumBean> getAlbums(Map<String, String> map);

    List<RecommendAlbumBean> getRecommendAlbums();

    Bitmap getThumbnail(int i, String str, long j, int i2, int i3, OptionsParcelable optionsParcelable);

    List<VirtualAlbumBean> getVirtualAlbums(Map<String, String> map);

    int isSupportQuery();

    /* loaded from: classes11.dex */
    public static abstract class Stub extends Binder implements IOpenCapability {
        static final int TRANSACTION_getAlbumDetail = 2;
        static final int TRANSACTION_getAlbums = 5;
        static final int TRANSACTION_getRecommendAlbums = 4;
        static final int TRANSACTION_getThumbnail = 1;
        static final int TRANSACTION_getVirtualAlbums = 3;
        static final int TRANSACTION_isSupportQuery = 6;

        /* loaded from: classes11.dex */
        public static class Proxy implements IOpenCapability {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ void lambda$getAlbumDetail$0(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ void lambda$getAlbums$2(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            /* access modifiers changed from: private */
            public static /* synthetic */ void lambda$getVirtualAlbums$1(Parcel parcel, String str, String str2) {
                parcel.writeString(str);
                parcel.writeString(str2);
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
            public List<MediaItemBean> getAlbumDetail(Map<String, String> map) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOpenCapability.DESCRIPTOR);
                    if (map == null) {
                        obtain.writeInt(-1);
                    } else {
                        obtain.writeInt(map.size());
                        map.forEach(new a(obtain));
                    }
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(MediaItemBean.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
            public List<AlbumBean> getAlbums(Map<String, String> map) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOpenCapability.DESCRIPTOR);
                    if (map == null) {
                        obtain.writeInt(-1);
                    } else {
                        obtain.writeInt(map.size());
                        map.forEach(new b(obtain));
                    }
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(AlbumBean.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getInterfaceDescriptor() {
                return IOpenCapability.DESCRIPTOR;
            }

            @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
            public List<RecommendAlbumBean> getRecommendAlbums() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOpenCapability.DESCRIPTOR);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(RecommendAlbumBean.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
            public Bitmap getThumbnail(int i, String str, long j, int i2, int i3, OptionsParcelable optionsParcelable) {
                Object obj;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOpenCapability.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeLong(j);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    a.b(obtain, optionsParcelable, 0);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    Parcelable.Creator creator = Bitmap.CREATOR;
                    if (obtain2.readInt() != 0) {
                        obj = creator.createFromParcel(obtain2);
                    } else {
                        obj = null;
                    }
                    return (Bitmap) obj;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
            public List<VirtualAlbumBean> getVirtualAlbums(Map<String, String> map) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOpenCapability.DESCRIPTOR);
                    if (map == null) {
                        obtain.writeInt(-1);
                    } else {
                        obtain.writeInt(map.size());
                        map.forEach(new c(obtain));
                    }
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createTypedArrayList(VirtualAlbumBean.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.oplus.ocs.gallery.galleryService.IOpenCapability
            public int isSupportQuery() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IOpenCapability.DESCRIPTOR);
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, IOpenCapability.DESCRIPTOR);
        }

        public static IOpenCapability asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IOpenCapability.DESCRIPTOR);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IOpenCapability)) {
                return new Proxy(iBinder);
            }
            return (IOpenCapability) queryLocalInterface;
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTransact$0(Parcel parcel, Map map, int i) {
            map.put(parcel.readString(), parcel.readString());
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTransact$1(Parcel parcel, Map map, int i) {
            map.put(parcel.readString(), parcel.readString());
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void lambda$onTransact$2(Parcel parcel, Map map, int i) {
            map.put(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IOpenCapability.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IOpenCapability.DESCRIPTOR);
                return true;
            }
            OptionsParcelable optionsParcelable = null;
            HashMap hashMap = null;
            HashMap hashMap2 = null;
            HashMap hashMap3 = null;
            switch (i) {
                case 1:
                    int readInt = parcel.readInt();
                    String readString = parcel.readString();
                    long readLong = parcel.readLong();
                    int readInt2 = parcel.readInt();
                    int readInt3 = parcel.readInt();
                    Parcelable.Creator<OptionsParcelable> creator = OptionsParcelable.CREATOR;
                    if (parcel.readInt() != 0) {
                        optionsParcelable = creator.createFromParcel(parcel);
                    }
                    Bitmap thumbnail = getThumbnail(readInt, readString, readLong, readInt2, readInt3, optionsParcelable);
                    parcel2.writeNoException();
                    a.b(parcel2, thumbnail, 1);
                    break;
                case 2:
                    int readInt4 = parcel.readInt();
                    if (readInt4 >= 0) {
                        hashMap3 = new HashMap();
                    }
                    IntStream.range(0, readInt4).forEach(new iga(parcel, hashMap3));
                    List<MediaItemBean> albumDetail = getAlbumDetail(hashMap3);
                    parcel2.writeNoException();
                    a.a(parcel2, albumDetail);
                    break;
                case 3:
                    int readInt5 = parcel.readInt();
                    if (readInt5 >= 0) {
                        hashMap2 = new HashMap();
                    }
                    IntStream.range(0, readInt5).forEach(new jga(parcel, hashMap2));
                    List<VirtualAlbumBean> virtualAlbums = getVirtualAlbums(hashMap2);
                    parcel2.writeNoException();
                    a.a(parcel2, virtualAlbums);
                    break;
                case 4:
                    List<RecommendAlbumBean> recommendAlbums = getRecommendAlbums();
                    parcel2.writeNoException();
                    a.a(parcel2, recommendAlbums);
                    break;
                case 5:
                    int readInt6 = parcel.readInt();
                    if (readInt6 >= 0) {
                        hashMap = new HashMap();
                    }
                    IntStream.range(0, readInt6).forEach(new kga(parcel, hashMap));
                    List<AlbumBean> albums = getAlbums(hashMap);
                    parcel2.writeNoException();
                    a.a(parcel2, albums);
                    break;
                case 6:
                    int isSupportQuery = isSupportQuery();
                    parcel2.writeNoException();
                    parcel2.writeInt(isSupportQuery);
                    break;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
