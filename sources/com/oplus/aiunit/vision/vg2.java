package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import android.util.ArrayMap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.drawable.IconCompat;
import com.oplus.linker.api.BundlerException;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import com.oplus.tbluniformeditor.meicam.effect.NveFxParam;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes11.dex */
public final class vg2 {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayMap f11242a;

    static {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(Boolean.class, "bool");
        arrayMap.put(Byte.class, "byte");
        arrayMap.put(Short.class, "short");
        arrayMap.put(Integer.class, "int");
        arrayMap.put(Long.class, PluginConfig.XML_TAG_LONG);
        arrayMap.put(Double.class, PluginConfig.XML_TAG_DOUBLE);
        arrayMap.put(Float.class, "float");
        arrayMap.put(String.class, "string");
        arrayMap.put(Parcelable.class, "parcelable");
        arrayMap.put(Map.class, "map");
        arrayMap.put(List.class, "list");
        arrayMap.put(IconCompat.class, "image");
        f11242a = arrayMap;
        ArrayMap arrayMap2 = new ArrayMap();
        arrayMap2.put(0, "primitive");
        arrayMap2.put(1, "binder");
        arrayMap2.put(2, "map");
        arrayMap2.put(3, "set");
        arrayMap2.put(4, "list");
        arrayMap2.put(5, NveFxParam.NVE_PARAM_TYPE_OBJECT);
        arrayMap2.put(6, "image");
    }

    public static Collection a(Bundle bundle, AbstractCollection abstractCollection) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("tag_value");
        if (parcelableArrayList == null) {
            Log.e("opsynergy.bundler", "Bundle is missing the collection");
            return null;
        }
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            abstractCollection.add(b((Bundle) ((Parcelable) it.next())));
        }
        return abstractCollection;
    }

    public static Object b(@NonNull Bundle bundle) {
        StringBuilder sb;
        Object e;
        Object obj;
        Object e2;
        StringBuilder sb2;
        String str;
        String str2;
        StringBuilder sb3;
        String str3;
        ClassLoader classLoader = vg2.class.getClassLoader();
        Objects.requireNonNull(classLoader);
        bundle.setClassLoader(classLoader);
        int i = bundle.getInt("tag_class_type");
        IconCompat iconCompat = null;
        switch (i) {
            case 0:
                Object obj2 = bundle.get("tag_value");
                if (obj2 == null) {
                    Log.e("opsynergy.bundler", "Bundle is missing the primitive value");
                }
                return obj2;
            case 1:
                IBinder binder = bundle.getBinder("tag_value");
                if (binder == null) {
                    Log.e("opsynergy.bundler", "Bundle is missing the binder");
                }
                String string = bundle.getString("tag_class_name");
                if (string == null) {
                    Log.e("opsynergy.bundler", "Bundle is missing IInterface class name");
                }
                try {
                    Object invoke = c(Class.forName(string), "asInterface").invoke(null, binder);
                    if (invoke == null) {
                        Log.e("opsynergy.bundler", "Failed to get interface from binder");
                    }
                    return invoke;
                } catch (ClassNotFoundException e3) {
                    e = e3;
                    sb = new StringBuilder("Binder for unknown IInterface: ");
                    sb.append(string);
                    sb.append(e);
                    Log.e("opsynergy.bundler", sb.toString());
                    return null;
                } catch (ReflectiveOperationException e4) {
                    e = e4;
                    sb = new StringBuilder("Method to create IInterface from a Binder is not accessible for interface: ");
                    sb.append(string);
                    sb.append(e);
                    Log.e("opsynergy.bundler", sb.toString());
                    return null;
                }
            case 2:
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("tag_value");
                if (parcelableArrayList == null) {
                    Log.e("opsynergy.bundler", "Bundle is missing the map ");
                    return null;
                }
                HashMap hashMap = new HashMap();
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    Bundle bundle2 = (Bundle) ((Parcelable) it.next());
                    Bundle bundle3 = bundle2.getBundle("tag_1");
                    Bundle bundle4 = bundle2.getBundle("tag_2");
                    if (bundle3 == null) {
                        Log.e("opsynergy.bundler", "Bundle is missing key");
                    } else {
                        Object b = b(bundle3);
                        if (bundle4 == null) {
                            obj = null;
                        } else {
                            obj = b(bundle4);
                        }
                        hashMap.put(b, obj);
                    }
                }
                return hashMap;
            case 3:
                try {
                    return a(bundle, new HashSet());
                } catch (BundlerException e5) {
                    Log.e("opsynergy.bundler", "deserializeSet" + e5);
                    return null;
                }
            case 4:
                try {
                    return a(bundle, new ArrayList());
                } catch (BundlerException e6) {
                    Log.e("opsynergy.bundler", "Bundle is missing key" + e6);
                    return null;
                }
            case 5:
                String string2 = bundle.getString("tag_class_name");
                if (string2 == null) {
                    Log.e("opsynergy.bundler", "Bundle is missing the class name");
                }
                try {
                    Class<?> cls = Class.forName(string2);
                    Constructor<?> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    Object newInstance = declaredConstructor.newInstance(new Object[0]);
                    Iterator it2 = d(cls).iterator();
                    while (it2.hasNext()) {
                        Field field = (Field) it2.next();
                        field.setAccessible(true);
                        String str4 = field.getDeclaringClass().getName() + field.getName();
                        Object obj3 = bundle.get(str4);
                        if (obj3 == null) {
                            obj3 = bundle.get(str4.replace("androidx.core.graphics.drawable.IconCompat", "android.support.v4.graphics.drawable.IconCompat"));
                        }
                        if (obj3 instanceof Bundle) {
                            field.set(newInstance, b((Bundle) obj3));
                        } else if (obj3 == null) {
                            Log.d("opsynergy.bundler", "Value is null for field: " + field);
                        }
                    }
                    return newInstance;
                } catch (ClassNotFoundException e7) {
                    e2 = e7;
                    sb2 = new StringBuilder("Object for unknown class: ");
                    sb2.append(string2);
                    sb2.append("exception ");
                    sb2.append(e2);
                    Log.e("opsynergy.bundler", sb2.toString());
                    return null;
                } catch (IllegalArgumentException e8) {
                    e2 = e8;
                    sb2 = new StringBuilder("Failed to deserialize class: ");
                    sb2.append(string2);
                    sb2.append("exception ");
                    sb2.append(e2);
                    Log.e("opsynergy.bundler", sb2.toString());
                    return null;
                } catch (NoSuchMethodException e9) {
                    e2 = e9;
                    sb2 = new StringBuilder("Object missing no args constructor: ");
                    sb2.append(string2);
                    sb2.append("exception ");
                    sb2.append(e2);
                    Log.e("opsynergy.bundler", sb2.toString());
                    return null;
                } catch (ReflectiveOperationException e10) {
                    e2 = e10;
                    sb2 = new StringBuilder("Constructor or field is not accessible: ");
                    sb2.append(string2);
                    sb2.append("exception ");
                    sb2.append(e2);
                    Log.e("opsynergy.bundler", sb2.toString());
                    return null;
                }
            case 6:
                Bundle bundle5 = bundle.getBundle("tag_value");
                if (bundle5 == null) {
                    str = "IconCompat bundle is null";
                } else {
                    iconCompat = IconCompat.createFromBundle(bundle5);
                    if (iconCompat == null) {
                        str = "Failed to create IconCompat from bundle";
                    }
                    return iconCompat;
                }
                Log.e("opsynergy.bundler", str);
                return iconCompat;
            case 7:
                String string3 = bundle.getString("tag_value");
                if (string3 == null) {
                    Log.e("opsynergy.bundler", "Missing enum name [" + string3 + "]");
                }
                String string4 = bundle.getString("tag_class_name");
                if (string4 == null) {
                    Log.e("opsynergy.bundler", "Missing enum className [" + string4 + "]");
                }
                try {
                    return c(Class.forName(string4), "valueOf").invoke(null, string3);
                } catch (ClassNotFoundException unused) {
                    sb3 = hbd.b("Enum class [", string4);
                    str3 = "] not found";
                    sb3.append(str3);
                    str2 = sb3.toString();
                    Log.e("opsynergy.bundler", str2);
                    return null;
                } catch (IllegalArgumentException unused2) {
                    str2 = k73.b("Enum value [", string3, "] does not exist in enum class [", string4, "]");
                    Log.e("opsynergy.bundler", str2);
                    return null;
                } catch (ReflectiveOperationException unused3) {
                    sb3 = hbd.b("Enum of class [", string4);
                    str3 = "] missing valueOf method";
                    sb3.append(str3);
                    str2 = sb3.toString();
                    Log.e("opsynergy.bundler", str2);
                    return null;
                }
            case 8:
                String string5 = bundle.getString("tag_value");
                if (string5 == null) {
                    Log.e("opsynergy.bundler", "Class is missing the class name");
                }
                try {
                    return Class.forName(string5);
                } catch (ClassNotFoundException unused4) {
                    Log.e("opsynergy.bundler", "Class is missing the class name" + string5);
                    return null;
                }
            case 9:
                try {
                    return bundle.getBinder("tag_value");
                } catch (Exception e11) {
                    Log.e("opsynergy.bundler", "deserializeIBinder exception" + e11);
                    return null;
                }
            default:
                Log.e("opsynergy.bundler", "Unsupported class type in bundle: " + i);
                return null;
        }
    }

    public static Method c(@Nullable Class<?> cls, String str) {
        if (cls == null || cls == Object.class) {
            Log.e("opsynergy.bundler", "No method " + str + " in class " + cls);
            return null;
        }
        Method[] declaredMethods = cls.getDeclaredMethods();
        for (Method method : declaredMethods) {
            if (method.getName().equals(str)) {
                method.setAccessible(true);
                return method;
            }
        }
        return c(cls.getSuperclass(), str);
    }

    public static ArrayList d(@Nullable Class cls) {
        ArrayList arrayList = new ArrayList();
        if (!(cls == null || cls == Object.class)) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (!Modifier.isStatic(field.getModifiers())) {
                    arrayList.add(field);
                }
            }
            arrayList.addAll(d(cls.getSuperclass()));
        }
        return arrayList;
    }

    public static Bundle e(Collection<Object> collection) {
        Bundle bundle = new Bundle(2);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (Object obj : collection) {
            arrayList.add(f(obj));
        }
        bundle.putParcelableArrayList("tag_value", arrayList);
        return bundle;
    }

    public static Bundle f(@Nullable Object obj) {
        String str;
        boolean z;
        boolean z2;
        Object obj2;
        String str2;
        if (obj != null) {
            Log.e("opsynergy.bundler", "Found cycle while bundling type ".concat(obj.getClass().getSimpleName()));
        }
        if (obj == null) {
            str = "Bundling of null object is not supported";
        } else if (obj instanceof IconCompat) {
            Bundle bundle = new Bundle(2);
            bundle.putInt("tag_class_type", 6);
            bundle.putBundle("tag_value", ((IconCompat) obj).toBundle());
            return bundle;
        } else if (obj instanceof IBinder) {
            Bundle bundle2 = new Bundle(3);
            bundle2.putInt("tag_class_type", 9);
            bundle2.putBinder("tag_value", (IBinder) obj);
            return bundle2;
        } else {
            boolean z3 = obj instanceof Boolean;
            if (z3 || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof String)) {
                z = true;
            } else {
                z = false;
            }
            if (z || (obj instanceof Parcelable)) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                Bundle bundle3 = new Bundle(2);
                bundle3.putInt("tag_class_type", 0);
                if (z3) {
                    bundle3.putBoolean("tag_value", ((Boolean) obj).booleanValue());
                } else if (obj instanceof Byte) {
                    bundle3.putByte("tag_value", ((Byte) obj).byteValue());
                } else if (obj instanceof Character) {
                    bundle3.putChar("tag_value", ((Character) obj).charValue());
                } else if (obj instanceof Short) {
                    bundle3.putShort("tag_value", ((Short) obj).shortValue());
                } else if (obj instanceof Integer) {
                    bundle3.putInt("tag_value", ((Integer) obj).intValue());
                } else if (obj instanceof Long) {
                    bundle3.putLong("tag_value", ((Long) obj).longValue());
                } else if (obj instanceof Double) {
                    bundle3.putDouble("tag_value", ((Double) obj).doubleValue());
                } else if (obj instanceof Float) {
                    bundle3.putFloat("tag_value", ((Float) obj).floatValue());
                } else if (obj instanceof String) {
                    bundle3.putString("tag_value", (String) obj);
                } else if (obj instanceof Parcelable) {
                    bundle3.putParcelable("tag_value", (Parcelable) obj);
                } else {
                    Log.e("opsynergy.bundler", "Unsupported primitive type: ".concat(obj.getClass().getName()));
                }
                return bundle3;
            } else if (obj instanceof IInterface) {
                IInterface iInterface = (IInterface) obj;
                Bundle bundle4 = new Bundle(3);
                String name = iInterface.getClass().getName();
                bundle4.putInt("tag_class_type", 1);
                bundle4.putBinder("tag_value", iInterface.asBinder());
                bundle4.putString("tag_class_name", name);
                return bundle4;
            } else if (obj instanceof Map) {
                Bundle bundle5 = new Bundle(2);
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Bundle bundle6 = new Bundle(2);
                    bundle6.putBundle("tag_1", f(entry.getKey()));
                    if (entry.getValue() != null) {
                        bundle6.putBundle("tag_2", f(entry.getValue()));
                    }
                    arrayList.add(bundle6);
                }
                bundle5.putInt("tag_class_type", 2);
                bundle5.putParcelableArrayList("tag_value", arrayList);
                return bundle5;
            } else if (obj instanceof List) {
                Bundle e = e((List) obj);
                e.putInt("tag_class_type", 4);
                return e;
            } else if (obj instanceof Set) {
                Bundle e2 = e((Set) obj);
                e2.putInt("tag_class_type", 3);
                return e2;
            } else if (obj.getClass().isEnum()) {
                Bundle bundle7 = new Bundle(3);
                bundle7.putInt("tag_class_type", 7);
                try {
                    str2 = (String) c(obj.getClass(), "name").invoke(obj, new Object[0]);
                } catch (ReflectiveOperationException unused) {
                    Log.e("opsynergy.bundler", "Enum missing name method");
                    str2 = SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
                }
                bundle7.putString("tag_value", str2);
                bundle7.putString("tag_class_name", obj.getClass().getName());
                return bundle7;
            } else if (obj instanceof Class) {
                Bundle bundle8 = new Bundle(2);
                bundle8.putInt("tag_class_type", 8);
                bundle8.putString("tag_value", ((Class) obj).getName());
                return bundle8;
            } else if (obj.getClass().isArray()) {
                str = "Object serializing contains an array, use a list or a set instead. ";
            } else {
                String name2 = obj.getClass().getName();
                try {
                    obj.getClass().getDeclaredConstructor(new Class[0]);
                } catch (NoSuchMethodException unused2) {
                    Log.e("opsynergy.bundler", "Class to deserialize is missing a no args constructor: ".concat(name2));
                }
                ArrayList d = d(obj.getClass());
                Bundle bundle9 = new Bundle(d.size() + 2);
                bundle9.putInt("tag_class_type", 5);
                bundle9.putString("tag_class_name", name2);
                Iterator it = d.iterator();
                while (it.hasNext()) {
                    Field field = (Field) it.next();
                    field.setAccessible(true);
                    String a2 = eq.a(field.getDeclaringClass().getName(), field.getName());
                    try {
                        obj2 = field.get(obj);
                    } catch (IllegalAccessException unused3) {
                        Log.e("opsynergy.bundler", "Field is not accessible: " + a2);
                        obj2 = null;
                    }
                    if (obj2 != null) {
                        field.getName();
                        bundle9.putParcelable(a2, f(obj2));
                    }
                }
                return bundle9;
            }
        }
        Log.e("opsynergy.bundler", str);
        return null;
    }
}
