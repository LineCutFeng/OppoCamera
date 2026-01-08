package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.Registry;
import com.bumptech.glide.a;
import com.bumptech.glide.c;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.c;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.oplus.aiunit.vision.av7;
import com.oplus.aiunit.vision.cx0;
import com.oplus.aiunit.vision.e1a;
import com.oplus.aiunit.vision.eel;
import com.oplus.aiunit.vision.eyi;
import com.oplus.aiunit.vision.f81;
import com.oplus.aiunit.vision.i65;
import com.oplus.aiunit.vision.j8n;
import com.oplus.aiunit.vision.k8n;
import com.oplus.aiunit.vision.k9i;
import com.oplus.aiunit.vision.kcn;
import com.oplus.aiunit.vision.l5n;
import com.oplus.aiunit.vision.nh2;
import com.oplus.aiunit.vision.nnc;
import com.oplus.aiunit.vision.onc;
import com.oplus.aiunit.vision.q7n;
import com.oplus.aiunit.vision.qj5;
import com.oplus.aiunit.vision.u77;
import com.oplus.aiunit.vision.uxi;
import com.oplus.aiunit.vision.vh2;
import com.oplus.aiunit.vision.yh2;
import com.oplus.aiunit.vision.ync;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: RegistryFactory.java */
/* loaded from: classes5.dex */
public final class sni {
    public static Registry a(a aVar, List list) {
        hxi hxi;
        hxi hxi2;
        u42 u42 = aVar.f1249a;
        c cVar = aVar.c;
        Context applicationContext = cVar.getApplicationContext();
        x69 x69 = cVar.h;
        Registry registry = new Registry();
        DefaultImageHeaderParser defaultImageHeaderParser = new DefaultImageHeaderParser();
        xta xta = registry.g;
        synchronized (xta) {
            xta.f12260a.add(defaultImageHeaderParser);
        }
        wd7 wd7 = new wd7();
        xta xta2 = registry.g;
        synchronized (xta2) {
            xta2.f12260a.add(wd7);
        }
        Resources resources = applicationContext.getResources();
        ArrayList d = registry.d();
        k61 k61 = aVar.d;
        wh2 wh2 = new wh2(applicationContext, d, u42, k61);
        kcn kcn = new kcn(u42, new kcn.g());
        com.bumptech.glide.load.resource.bitmap.a aVar2 = new com.bumptech.glide.load.resource.bitmap.a(registry.d(), resources.getDisplayMetrics(), u42, k61);
        if (x69.f11990a.containsKey(u69.class)) {
            hxi2 = new w2b();
            hxi = new th2();
        } else {
            hxi = new sh2(aVar2);
            hxi2 = new com.bumptech.glide.load.resource.bitmap.c(aVar2, k61);
        }
        registry.a(new cx0.c(new cx0(d, k61)), InputStream.class, Drawable.class, "Animation");
        registry.a(new cx0.b(new cx0(d, k61)), ByteBuffer.class, Drawable.class, "Animation");
        nxi nxi = new nxi(applicationContext);
        t32 t32 = new t32(k61);
        c32 c32 = new c32();
        h19 h19 = new h19();
        ContentResolver contentResolver = applicationContext.getContentResolver();
        uh2 uh2 = new uh2();
        u77 u77 = registry.b;
        synchronized (u77) {
            u77.f10687a.add(new u77.a(ByteBuffer.class, uh2));
        }
        gdl gdl = new gdl(k61);
        u77 u772 = registry.b;
        synchronized (u772) {
            u772.f10687a.add(new u77.a(InputStream.class, gdl));
        }
        registry.a(hxi, ByteBuffer.class, Bitmap.class, "Bitmap");
        registry.a(hxi2, InputStream.class, Bitmap.class, "Bitmap");
        String str = Build.FINGERPRINT;
        if (!"robolectric".equals(str)) {
            registry.a(new dte(aVar2), ParcelFileDescriptor.class, Bitmap.class, "Bitmap");
        }
        registry.a(new kcn(u42, new kcn.c()), AssetFileDescriptor.class, Bitmap.class, "Bitmap");
        registry.a(kcn, ParcelFileDescriptor.class, Bitmap.class, "Bitmap");
        l5n.a<?> aVar3 = l5n.a.f6635a;
        registry.c(Bitmap.class, Bitmap.class, aVar3);
        registry.a(new j5n(), Bitmap.class, Bitmap.class, "Bitmap");
        registry.b(Bitmap.class, t32);
        registry.a(new q32(resources, hxi), ByteBuffer.class, BitmapDrawable.class, "BitmapDrawable");
        registry.a(new q32(resources, hxi2), InputStream.class, BitmapDrawable.class, "BitmapDrawable");
        registry.a(new q32(resources, kcn), ParcelFileDescriptor.class, BitmapDrawable.class, "BitmapDrawable");
        registry.b(BitmapDrawable.class, new r32(u42, t32));
        registry.a(new hdl(d, wh2, k61), InputStream.class, GifDrawable.class, "Animation");
        registry.a(wh2, ByteBuffer.class, GifDrawable.class, "Animation");
        registry.b(GifDrawable.class, new i19());
        registry.c(f19.class, f19.class, aVar3);
        registry.a(new q19(u42), f19.class, Bitmap.class, "Bitmap");
        registry.a(nxi, Uri.class, Drawable.class, "legacy_append");
        registry.a(new axi(nxi, u42), Uri.class, Bitmap.class, "legacy_append");
        registry.g(new yh2.a());
        registry.c(File.class, ByteBuffer.class, new vh2.b());
        registry.c(File.class, InputStream.class, new av7.e());
        registry.a(new hu7(), File.class, File.class, "legacy_append");
        registry.c(File.class, ParcelFileDescriptor.class, new av7.b());
        registry.c(File.class, File.class, aVar3);
        registry.g(new c.a(k61));
        if (!"robolectric".equals(str)) {
            registry.g(new ParcelFileDescriptorRewinder.a());
        }
        qj5.c cVar2 = new qj5.c(applicationContext);
        qj5.a aVar4 = new qj5.a(applicationContext);
        qj5.b bVar = new qj5.b(applicationContext);
        Class cls = Integer.TYPE;
        registry.c(cls, InputStream.class, cVar2);
        registry.c(Integer.class, InputStream.class, cVar2);
        registry.c(cls, AssetFileDescriptor.class, aVar4);
        registry.c(Integer.class, AssetFileDescriptor.class, aVar4);
        registry.c(cls, Drawable.class, bVar);
        registry.c(Integer.class, Drawable.class, bVar);
        registry.c(Uri.class, InputStream.class, new eyi.b(applicationContext));
        registry.c(Uri.class, AssetFileDescriptor.class, new eyi.a(applicationContext));
        uxi.c cVar3 = new uxi.c(resources);
        uxi.a aVar5 = new uxi.a(resources);
        uxi.b bVar2 = new uxi.b(resources);
        registry.c(Integer.class, Uri.class, cVar3);
        registry.c(cls, Uri.class, cVar3);
        registry.c(Integer.class, AssetFileDescriptor.class, aVar5);
        registry.c(cls, AssetFileDescriptor.class, aVar5);
        registry.c(Integer.class, InputStream.class, bVar2);
        registry.c(cls, InputStream.class, bVar2);
        registry.c(String.class, InputStream.class, new i65.c());
        registry.c(Uri.class, InputStream.class, new i65.c());
        registry.c(String.class, InputStream.class, new eel.c());
        registry.c(String.class, ParcelFileDescriptor.class, new eel.b());
        registry.c(String.class, AssetFileDescriptor.class, new eel.a());
        registry.c(Uri.class, InputStream.class, new f81.c(applicationContext.getAssets()));
        registry.c(Uri.class, AssetFileDescriptor.class, new f81.b(applicationContext.getAssets()));
        registry.c(Uri.class, InputStream.class, new onc.a(applicationContext));
        registry.c(Uri.class, InputStream.class, new ync.a(applicationContext));
        registry.c(Uri.class, InputStream.class, new k9i.c(applicationContext));
        registry.c(Uri.class, ParcelFileDescriptor.class, new k9i.b(applicationContext));
        registry.c(Uri.class, InputStream.class, new q7n.d(contentResolver));
        registry.c(Uri.class, ParcelFileDescriptor.class, new q7n.b(contentResolver));
        registry.c(Uri.class, AssetFileDescriptor.class, new q7n.a(contentResolver));
        registry.c(Uri.class, InputStream.class, new k8n.a());
        registry.c(URL.class, InputStream.class, new j8n.a());
        registry.c(Uri.class, File.class, new nnc.a(applicationContext));
        registry.c(b79.class, InputStream.class, new e1a.a());
        registry.c(byte[].class, ByteBuffer.class, new nh2.a());
        registry.c(byte[].class, InputStream.class, new nh2.d());
        registry.c(Uri.class, Uri.class, aVar3);
        registry.c(Drawable.class, Drawable.class, aVar3);
        registry.a(new k5n(), Drawable.class, Drawable.class, "legacy_append");
        registry.h(Bitmap.class, BitmapDrawable.class, new s32(resources));
        registry.h(Bitmap.class, byte[].class, c32);
        registry.h(Drawable.class, byte[].class, new sv5(u42, c32, h19));
        registry.h(GifDrawable.class, byte[].class, h19);
        kcn kcn2 = new kcn(u42, new kcn.d());
        registry.a(kcn2, ByteBuffer.class, Bitmap.class, "legacy_append");
        registry.a(new q32(resources, kcn2), ByteBuffer.class, BitmapDrawable.class, "legacy_append");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            y69 y69 = (y69) it.next();
            try {
                y69.a();
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ".concat(y69.getClass().getName()), e);
            }
        }
        return registry;
    }
}
