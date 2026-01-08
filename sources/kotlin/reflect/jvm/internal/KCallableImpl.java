package kotlin.reflect.jvm.internal;

import androidx.core.app.NotificationCompat;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tbluniformeditor.plugins.pool.meta.profile.PluginConfig;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KCallable;
import kotlin.reflect.KClass;
import kotlin.reflect.KParameter;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KVisibility;
import kotlin.reflect.full.IllegalCallableAccessException;
import kotlin.reflect.jvm.KTypesJvm;
import kotlin.reflect.jvm.ReflectJvmMapping;
import kotlin.reflect.jvm.internal.ReflectProperties;
import kotlin.reflect.jvm.internal.calls.Caller;
import kotlin.reflect.jvm.internal.calls.ValueClassAwareCallerKt;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;

/* compiled from: KCallableImpl.kt */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J%\u0010<\u001a\u00028\u00002\u0016\u0010=\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b0\u0007\"\u0004\u0018\u00010\bH\u0016¢\u0006\u0002\u0010>J#\u0010?\u001a\u00028\u00002\u0014\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\b0@H\u0002¢\u0006\u0002\u0010AJ#\u0010B\u001a\u00028\u00002\u0014\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\b0@H\u0016¢\u0006\u0002\u0010AJ3\u0010C\u001a\u00028\u00002\u0014\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\b0@2\f\u0010D\u001a\b\u0012\u0002\b\u0003\u0018\u00010EH\u0000¢\u0006\u0004\bF\u0010GJ\u0010\u0010H\u001a\u00020\b2\u0006\u0010I\u001a\u000202H\u0002J\n\u0010J\u001a\u0004\u0018\u00010KH\u0002J\u0015\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0002¢\u0006\u0002\u0010MJ\u0010\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u000fH\u0002R,\u0010\u0005\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\b \t*\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u00070\u00070\u0006X\u0004¢\u0006\u0002\n\u0000R(\u0010\n\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\f \t*\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u000b0\u0006X\u0004¢\u0006\u0002\n\u0000R>\u0010\r\u001a2\u0012.\u0012,\u0012\u0004\u0012\u00020\u000f \t*\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u00100\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00100\u0006X\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n \t*\u0004\u0018\u00010\u00120\u00120\u0006X\u0004¢\u0006\u0002\n\u0000R(\u0010\u0013\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0014 \t*\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000b0\u000b0\u0006X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8VX\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0012\u0010\u001c\u001a\u00020\u001dX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0018\u0010 \u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u001bR\u0012\u0010\"\u001a\u00020#X¦\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020'8VX\u0004¢\u0006\u0006\u001a\u0004\b&\u0010(R\u0014\u0010)\u001a\u00020'8DX\u0004¢\u0006\u0006\u001a\u0004\b)\u0010(R\u0012\u0010*\u001a\u00020'X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010(R\u0014\u0010+\u001a\u00020'8VX\u0004¢\u0006\u0006\u001a\u0004\b+\u0010(R\u0014\u0010,\u001a\u00020'8VX\u0004¢\u0006\u0006\u001a\u0004\b,\u0010(R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000b8VX\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0017R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020'00X\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\u0002028VX\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u001a\u00105\u001a\b\u0012\u0004\u0012\u0002060\u000b8VX\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\u0017R\u0016\u00108\u001a\u0004\u0018\u0001098VX\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006Q"}, d2 = {"Lkotlin/reflect/jvm/internal/KCallableImpl;", "R", "Lkotlin/reflect/KCallable;", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "()V", "_absentArguments", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "", "", "kotlin.jvm.PlatformType", "_annotations", "", "", "_parameters", "Ljava/util/ArrayList;", "Lkotlin/reflect/KParameter;", "Lkotlin/collections/ArrayList;", "_returnType", "Lkotlin/reflect/jvm/internal/KTypeImpl;", "_typeParameters", "Lkotlin/reflect/jvm/internal/KTypeParameterImpl;", "annotations", "getAnnotations", "()Ljava/util/List;", AIAskManager.KEY_AI_SEARCH_CALLER, "Lkotlin/reflect/jvm/internal/calls/Caller;", "getCaller", "()Lkotlin/reflect/jvm/internal/calls/Caller;", TtmlNode.RUBY_CONTAINER, "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "getContainer", "()Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "defaultCaller", "getDefaultCaller", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;", "isAbstract", "", "()Z", "isAnnotationConstructor", "isBound", "isFinal", "isOpen", "parameters", "getParameters", "parametersNeedMFVCFlattening", "Lkotlin/Lazy;", "returnType", "Lkotlin/reflect/KType;", "getReturnType", "()Lkotlin/reflect/KType;", "typeParameters", "Lkotlin/reflect/KTypeParameter;", "getTypeParameters", "visibility", "Lkotlin/reflect/KVisibility;", "getVisibility", "()Lkotlin/reflect/KVisibility;", NotificationCompat.CATEGORY_CALL, Constants.MessagerConstants.ARGS_KEY, "([Ljava/lang/Object;)Ljava/lang/Object;", "callAnnotationConstructor", "", "(Ljava/util/Map;)Ljava/lang/Object;", "callBy", "callDefaultMethod", "continuationArgument", "Lkotlin/coroutines/Continuation;", "callDefaultMethod$kotlin_reflection", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultEmptyArray", "type", "extractContinuationArgument", "Ljava/lang/reflect/Type;", "getAbsentArguments", "()[Ljava/lang/Object;", "getParameterTypeSize", "", PluginConfig.XML_TAG_PARAMETER, "kotlin-reflection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nKCallableImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KCallableImpl.kt\nkotlin/reflect/jvm/internal/KCallableImpl\n+ 2 util.kt\nkotlin/reflect/jvm/internal/UtilKt\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,276:1\n227#2,5:277\n227#2,2:282\n229#2,3:285\n227#2,5:288\n227#2,5:293\n227#2,2:303\n229#2,3:307\n26#3:284\n1#4:298\n1549#5:299\n1620#5,3:300\n37#6,2:305\n*S KotlinDebug\n*F\n+ 1 KCallableImpl.kt\nkotlin/reflect/jvm/internal/KCallableImpl\n*L\n107#1:277,5\n158#1:282,2\n158#1:285,3\n206#1:288,5\n214#1:293,5\n248#1:303,2\n248#1:307,3\n159#1:284\n234#1:299\n234#1:300,3\n249#1:305,2\n*E\n"})
/* loaded from: classes12.dex */
public abstract class KCallableImpl<R> implements KCallable<R>, KTypeParameterOwnerImpl {
    private final ReflectProperties.LazySoftVal<Object[]> _absentArguments;
    private final ReflectProperties.LazySoftVal<List<Annotation>> _annotations;
    private final ReflectProperties.LazySoftVal<ArrayList<KParameter>> _parameters;
    private final ReflectProperties.LazySoftVal<KTypeImpl> _returnType;
    private final ReflectProperties.LazySoftVal<List<KTypeParameterImpl>> _typeParameters;
    private final Lazy<Boolean> parametersNeedMFVCFlattening = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Function0<Boolean>(this) { // from class: kotlin.reflect.jvm.internal.KCallableImpl$parametersNeedMFVCFlattening$1
        final /* synthetic */ KCallableImpl<R> this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.reflect.jvm.internal.KCallableImpl<? extends R> */
        /* JADX WARN: Multi-variable type inference failed */
        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            List<KParameter> parameters = this.this$0.getParameters();
            boolean z = false;
            if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
                Iterator<T> it = parameters.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (UtilKt.getNeedsMultiFieldValueClassFlattening(((KParameter) it.next()).getType())) {
                            z = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    });

    public KCallableImpl() {
        ReflectProperties.LazySoftVal<List<Annotation>> lazySoft = ReflectProperties.lazySoft(new Function0<List<? extends Annotation>>(this) { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_annotations$1
            final /* synthetic */ KCallableImpl<R> this$0;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.reflect.jvm.internal.KCallableImpl<? extends R> */
            /* JADX WARN: Multi-variable type inference failed */
            {
                this.this$0 = r1;
            }

            /* Return type fixed from 'java.util.List<java.lang.annotation.Annotation>' to match base method */
            @Override // kotlin.jvm.functions.Function0
            public final List<? extends Annotation> invoke() {
                return UtilKt.computeAnnotations(this.this$0.getDescriptor());
            }
        });
        Intrinsics.checkNotNullExpressionValue(lazySoft, "lazySoft(...)");
        this._annotations = lazySoft;
        ReflectProperties.LazySoftVal<ArrayList<KParameter>> lazySoft2 = ReflectProperties.lazySoft(new Function0<ArrayList<KParameter>>(this) { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1
            final /* synthetic */ KCallableImpl<R> this$0;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.reflect.jvm.internal.KCallableImpl<? extends R> */
            /* JADX WARN: Multi-variable type inference failed */
            {
                this.this$0 = r1;
            }

            @Override // kotlin.jvm.functions.Function0
            public final ArrayList<KParameter> invoke() {
                int i;
                final CallableMemberDescriptor descriptor = this.this$0.getDescriptor();
                ArrayList<KParameter> arrayList = new ArrayList<>();
                if (!this.this$0.isBound()) {
                    final ReceiverParameterDescriptor instanceReceiverParameter = UtilKt.getInstanceReceiverParameter(descriptor);
                    if (instanceReceiverParameter != null) {
                        arrayList.add(new KParameterImpl(this.this$0, 0, KParameter.Kind.INSTANCE, new Function0<ParameterDescriptor>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1.1
                            @Override // kotlin.jvm.functions.Function0
                            public final ParameterDescriptor invoke() {
                                return instanceReceiverParameter;
                            }
                        }));
                        i = 1;
                    } else {
                        i = 0;
                    }
                    final ReceiverParameterDescriptor extensionReceiverParameter = descriptor.getExtensionReceiverParameter();
                    if (extensionReceiverParameter != null) {
                        i++;
                        arrayList.add(new KParameterImpl(this.this$0, i, KParameter.Kind.EXTENSION_RECEIVER, new Function0<ParameterDescriptor>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1.2
                            @Override // kotlin.jvm.functions.Function0
                            public final ParameterDescriptor invoke() {
                                return extensionReceiverParameter;
                            }
                        }));
                    }
                } else {
                    i = 0;
                }
                int size = descriptor.getValueParameters().size();
                for (final int i2 = 0; i2 < size; i2++) {
                    i++;
                    arrayList.add(new KParameterImpl(this.this$0, i, KParameter.Kind.VALUE, new Function0<ParameterDescriptor>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1.3
                        @Override // kotlin.jvm.functions.Function0
                        public final ParameterDescriptor invoke() {
                            ValueParameterDescriptor valueParameterDescriptor = descriptor.getValueParameters().get(i2);
                            Intrinsics.checkNotNullExpressionValue(valueParameterDescriptor, "get(...)");
                            return valueParameterDescriptor;
                        }
                    }));
                }
                if (this.this$0.isAnnotationConstructor() && (descriptor instanceof JavaCallableMemberDescriptor) && arrayList.size() > 1) {
                    CollectionsKt.sortWith(arrayList, 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0083: INVOKE  
                          (r1v0 'arrayList' java.util.ArrayList<kotlin.reflect.KParameter>)
                          (wrap: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1$invoke$$inlined$sortBy$1 : 0x0080: CONSTRUCTOR  (r11v5 kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1$invoke$$inlined$sortBy$1 A[REMOVE]) =  call: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1$invoke$$inlined$sortBy$1.<init>():void type: CONSTRUCTOR)
                         type: STATIC call: kotlin.collections.CollectionsKt.sortWith(java.util.List, java.util.Comparator):void in method: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1.invoke():java.util.ArrayList<kotlin.reflect.KParameter>, file: classes12.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:285)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:248)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:105)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:94)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:137)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:137)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:65)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:261)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:254)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:349)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:302)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:271)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                        	at java.base/java.util.ArrayList.forEach(Unknown Source)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1$invoke$$inlined$sortBy$1, state: NOT_LOADED
                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:259)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:675)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:393)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:141)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:120)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:104)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:976)
                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:801)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:397)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:278)
                        	... 21 more
                        */
                    /*
                        this = this;
                        kotlin.reflect.jvm.internal.KCallableImpl<R> r0 = r11.this$0
                        kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r0 = r0.getDescriptor()
                        java.util.ArrayList r1 = new java.util.ArrayList
                        r1.<init>()
                        kotlin.reflect.jvm.internal.KCallableImpl<R> r2 = r11.this$0
                        boolean r2 = r2.isBound()
                        r3 = 1
                        r4 = 0
                        if (r2 != 0) goto L_0x004a
                        kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor r2 = kotlin.reflect.jvm.internal.UtilKt.getInstanceReceiverParameter(r0)
                        if (r2 == 0) goto L_0x002e
                        kotlin.reflect.jvm.internal.KParameterImpl r5 = new kotlin.reflect.jvm.internal.KParameterImpl
                        kotlin.reflect.jvm.internal.KCallableImpl<R> r6 = r11.this$0
                        kotlin.reflect.KParameter$Kind r7 = kotlin.reflect.KParameter.Kind.INSTANCE
                        kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1$1 r8 = new kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1$1
                        r8.<init>(r2)
                        r5.<init>(r6, r4, r7, r8)
                        r1.add(r5)
                        r2 = r3
                        goto L_0x002f
                    L_0x002e:
                        r2 = r4
                    L_0x002f:
                        kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor r5 = r0.getExtensionReceiverParameter()
                        if (r5 == 0) goto L_0x004b
                        kotlin.reflect.jvm.internal.KParameterImpl r6 = new kotlin.reflect.jvm.internal.KParameterImpl
                        kotlin.reflect.jvm.internal.KCallableImpl<R> r7 = r11.this$0
                        int r8 = r2 + 1
                        kotlin.reflect.KParameter$Kind r9 = kotlin.reflect.KParameter.Kind.EXTENSION_RECEIVER
                        kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1$2 r10 = new kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1$2
                        r10.<init>(r5)
                        r6.<init>(r7, r2, r9, r10)
                        r1.add(r6)
                        r2 = r8
                        goto L_0x004b
                    L_0x004a:
                        r2 = r4
                    L_0x004b:
                        java.util.List r5 = r0.getValueParameters()
                        int r5 = r5.size()
                    L_0x0053:
                        if (r4 >= r5) goto L_0x006c
                        kotlin.reflect.jvm.internal.KParameterImpl r6 = new kotlin.reflect.jvm.internal.KParameterImpl
                        kotlin.reflect.jvm.internal.KCallableImpl<R> r7 = r11.this$0
                        int r8 = r2 + 1
                        kotlin.reflect.KParameter$Kind r9 = kotlin.reflect.KParameter.Kind.VALUE
                        kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1$3 r10 = new kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1$3
                        r10.<init>(r0, r4)
                        r6.<init>(r7, r2, r9, r10)
                        r1.add(r6)
                        int r4 = r4 + 1
                        r2 = r8
                        goto L_0x0053
                    L_0x006c:
                        kotlin.reflect.jvm.internal.KCallableImpl<R> r11 = r11.this$0
                        boolean r11 = r11.isAnnotationConstructor()
                        if (r11 == 0) goto L_0x0086
                        boolean r11 = r0 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor
                        if (r11 == 0) goto L_0x0086
                        int r11 = r1.size()
                        if (r11 <= r3) goto L_0x0086
                        kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1$invoke$$inlined$sortBy$1 r11 = new kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1$invoke$$inlined$sortBy$1
                        r11.<init>()
                        kotlin.collections.CollectionsKt.sortWith(r1, r11)
                    L_0x0086:
                        r1.trimToSize()
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.KCallableImpl$_parameters$1.invoke():java.util.ArrayList");
                }
            });
            Intrinsics.checkNotNullExpressionValue(lazySoft2, "lazySoft(...)");
            this._parameters = lazySoft2;
            ReflectProperties.LazySoftVal<KTypeImpl> lazySoft3 = ReflectProperties.lazySoft(new Function0<KTypeImpl>(this) { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_returnType$1
                final /* synthetic */ KCallableImpl<R> this$0;

                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.reflect.jvm.internal.KCallableImpl<? extends R> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.this$0 = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final KTypeImpl invoke() {
                    KotlinType returnType = this.this$0.getDescriptor().getReturnType();
                    Intrinsics.checkNotNull(returnType);
                    final KCallableImpl<R> kCallableImpl = this.this$0;
                    return new KTypeImpl(returnType, new Function0<Type>() { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_returnType$1.1
                        @Override // kotlin.jvm.functions.Function0
                        public final Type invoke() {
                            Type type = kCallableImpl.extractContinuationArgument();
                            return type == null ? kCallableImpl.getCaller().getReturnType() : type;
                        }
                    });
                }
            });
            Intrinsics.checkNotNullExpressionValue(lazySoft3, "lazySoft(...)");
            this._returnType = lazySoft3;
            ReflectProperties.LazySoftVal<List<KTypeParameterImpl>> lazySoft4 = ReflectProperties.lazySoft(new Function0<List<? extends KTypeParameterImpl>>(this) { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_typeParameters$1
                final /* synthetic */ KCallableImpl<R> this$0;

                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.reflect.jvm.internal.KCallableImpl<? extends R> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.this$0 = r1;
                }

                /* Return type fixed from 'java.util.List<kotlin.reflect.jvm.internal.KTypeParameterImpl>' to match base method */
                @Override // kotlin.jvm.functions.Function0
                public final List<? extends KTypeParameterImpl> invoke() {
                    List<TypeParameterDescriptor> typeParameters = this.this$0.getDescriptor().getTypeParameters();
                    Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
                    List<TypeParameterDescriptor> list = typeParameters;
                    KTypeParameterOwnerImpl kTypeParameterOwnerImpl = this.this$0;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (TypeParameterDescriptor typeParameterDescriptor : list) {
                        Intrinsics.checkNotNull(typeParameterDescriptor);
                        arrayList.add(new KTypeParameterImpl(kTypeParameterOwnerImpl, typeParameterDescriptor));
                    }
                    return arrayList;
                }
            });
            Intrinsics.checkNotNullExpressionValue(lazySoft4, "lazySoft(...)");
            this._typeParameters = lazySoft4;
            ReflectProperties.LazySoftVal<Object[]> lazySoft5 = ReflectProperties.lazySoft(new Function0<Object[]>(this) { // from class: kotlin.reflect.jvm.internal.KCallableImpl$_absentArguments$1
                final /* synthetic */ KCallableImpl<R> this$0;

                /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.reflect.jvm.internal.KCallableImpl<? extends R> */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.this$0 = r1;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object[] invoke() {
                    int i;
                    List<KParameter> parameters = this.this$0.getParameters();
                    int size = (this.this$0.isSuspend() ? 1 : 0) + parameters.size();
                    if (((Boolean) this.this$0.parametersNeedMFVCFlattening.getValue()).booleanValue()) {
                        KCallableImpl<R> kCallableImpl = this.this$0;
                        i = 0;
                        for (KParameter kParameter : parameters) {
                            i += kParameter.getKind() == KParameter.Kind.VALUE ? kCallableImpl.getParameterTypeSize(kParameter) : 0;
                        }
                    } else {
                        List<KParameter> list = parameters;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            i = 0;
                            for (KParameter kParameter2 : list) {
                                if ((kParameter2.getKind() == KParameter.Kind.VALUE ? 1 : null) != null && (i = i + 1) < 0) {
                                    CollectionsKt.throwCountOverflow();
                                }
                            }
                        } else {
                            i = 0;
                        }
                    }
                    int i2 = ((i + 32) - 1) / 32;
                    Object[] objArr = new Object[size + i2 + 1];
                    KCallableImpl<R> kCallableImpl2 = this.this$0;
                    for (KParameter kParameter3 : parameters) {
                        if (kParameter3.isOptional() && !UtilKt.isInlineClassType(kParameter3.getType())) {
                            objArr[kParameter3.getIndex()] = UtilKt.defaultPrimitiveValue(ReflectJvmMapping.getJavaType(kParameter3.getType()));
                        } else if (kParameter3.isVararg()) {
                            objArr[kParameter3.getIndex()] = kCallableImpl2.defaultEmptyArray(kParameter3.getType());
                        }
                    }
                    for (int i3 = 0; i3 < i2; i3++) {
                        objArr[size + i3] = 0;
                    }
                    return objArr;
                }
            });
            Intrinsics.checkNotNullExpressionValue(lazySoft5, "lazySoft(...)");
            this._absentArguments = lazySoft5;
        }

        private final R callAnnotationConstructor(Map<KParameter, ? extends Object> map) {
            Object obj;
            List<KParameter> parameters = getParameters();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(parameters, 10));
            for (KParameter kParameter : parameters) {
                if (map.containsKey(kParameter)) {
                    obj = map.get(kParameter);
                    if (obj == null) {
                        throw new IllegalArgumentException("Annotation argument value cannot be null (" + kParameter + ')');
                    }
                } else if (kParameter.isOptional()) {
                    obj = null;
                } else if (kParameter.isVararg()) {
                    obj = defaultEmptyArray(kParameter.getType());
                } else {
                    throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter);
                }
                arrayList.add(obj);
            }
            Caller<?> defaultCaller = getDefaultCaller();
            if (defaultCaller != null) {
                try {
                    return (R) defaultCaller.call(arrayList.toArray(new Object[0]));
                } catch (IllegalAccessException e) {
                    throw new IllegalCallableAccessException(e);
                }
            } else {
                throw new KotlinReflectionInternalError("This callable does not support a default call: " + getDescriptor());
            }
        }

        /* access modifiers changed from: private */
        public final Object defaultEmptyArray(KType kType) {
            Class javaClass = JvmClassMappingKt.getJavaClass((KClass) KTypesJvm.getJvmErasure(kType));
            if (javaClass.isArray()) {
                Object newInstance = Array.newInstance(javaClass.getComponentType(), 0);
                Intrinsics.checkNotNullExpressionValue(newInstance, "run(...)");
                return newInstance;
            }
            throw new KotlinReflectionInternalError("Cannot instantiate the default empty array of type " + javaClass.getSimpleName() + ", because it is not an array type");
        }

        /* access modifiers changed from: private */
        public final Type extractContinuationArgument() {
            ParameterizedType parameterizedType;
            Type type;
            WildcardType wildcardType;
            Type[] lowerBounds;
            if (!isSuspend()) {
                return null;
            }
            Object lastOrNull = CollectionsKt.lastOrNull((List<? extends Object>) getCaller().getParameterTypes());
            if (lastOrNull instanceof ParameterizedType) {
                parameterizedType = (ParameterizedType) lastOrNull;
            } else {
                parameterizedType = null;
            }
            if (parameterizedType != null) {
                type = parameterizedType.getRawType();
            } else {
                type = null;
            }
            if (!Intrinsics.areEqual(type, Continuation.class)) {
                return null;
            }
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
            Object single = ArraysKt.single(actualTypeArguments);
            if (single instanceof WildcardType) {
                wildcardType = (WildcardType) single;
            } else {
                wildcardType = null;
            }
            if (wildcardType == null || (lowerBounds = wildcardType.getLowerBounds()) == null) {
                return null;
            }
            return (Type) ArraysKt.first(lowerBounds);
        }

        private final Object[] getAbsentArguments() {
            return (Object[]) this._absentArguments.invoke().clone();
        }

        /* access modifiers changed from: private */
        public final int getParameterTypeSize(KParameter kParameter) {
            if (!this.parametersNeedMFVCFlattening.getValue().booleanValue()) {
                throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before".toString());
            } else if (!UtilKt.getNeedsMultiFieldValueClassFlattening(kParameter.getType())) {
                return 1;
            } else {
                KType type = kParameter.getType();
                Intrinsics.checkNotNull(type, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
                List<Method> mfvcUnboxMethods = ValueClassAwareCallerKt.getMfvcUnboxMethods(TypeSubstitutionKt.asSimpleType(((KTypeImpl) type).getType()));
                Intrinsics.checkNotNull(mfvcUnboxMethods);
                return mfvcUnboxMethods.size();
            }
        }

        @Override // kotlin.reflect.KCallable
        public R call(Object... objArr) {
            Intrinsics.checkNotNullParameter(objArr, Constants.MessagerConstants.ARGS_KEY);
            try {
                return (R) getCaller().call(objArr);
            } catch (IllegalAccessException e) {
                throw new IllegalCallableAccessException(e);
            }
        }

        @Override // kotlin.reflect.KCallable
        public R callBy(Map<KParameter, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(map, Constants.MessagerConstants.ARGS_KEY);
            if (isAnnotationConstructor()) {
                return callAnnotationConstructor(map);
            }
            return callDefaultMethod$kotlin_reflection(map, null);
        }

        public final R callDefaultMethod$kotlin_reflection(Map<KParameter, ? extends Object> map, Continuation<?> continuation) {
            int i;
            Intrinsics.checkNotNullParameter(map, Constants.MessagerConstants.ARGS_KEY);
            List<KParameter> parameters = getParameters();
            boolean z = false;
            if (parameters.isEmpty()) {
                try {
                    return (R) getCaller().call(isSuspend() ? new Continuation[]{continuation} : new Continuation[0]);
                } catch (IllegalAccessException e) {
                    throw new IllegalCallableAccessException(e);
                }
            } else {
                int size = (isSuspend() ? 1 : 0) + parameters.size();
                Object[] absentArguments = getAbsentArguments();
                if (isSuspend()) {
                    absentArguments[parameters.size()] = continuation;
                }
                boolean booleanValue = this.parametersNeedMFVCFlattening.getValue().booleanValue();
                int i2 = 0;
                for (KParameter kParameter : parameters) {
                    if (booleanValue) {
                        i = getParameterTypeSize(kParameter);
                    } else {
                        i = 1;
                    }
                    if (map.containsKey(kParameter)) {
                        absentArguments[kParameter.getIndex()] = map.get(kParameter);
                    } else if (kParameter.isOptional()) {
                        if (booleanValue) {
                            int i3 = i2 + i;
                            for (int i4 = i2; i4 < i3; i4++) {
                                int i5 = (i4 / 32) + size;
                                Object obj = absentArguments[i5];
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                                absentArguments[i5] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i4 % 32)));
                            }
                        } else {
                            int i6 = (i2 / 32) + size;
                            Object obj2 = absentArguments[i6];
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                            absentArguments[i6] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i2 % 32)));
                        }
                        z = true;
                    } else if (!kParameter.isVararg()) {
                        throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter);
                    }
                    if (kParameter.getKind() == KParameter.Kind.VALUE) {
                        i2 += i;
                    }
                }
                if (!z) {
                    try {
                        Caller<?> caller = getCaller();
                        Object[] copyOf = Arrays.copyOf(absentArguments, size);
                        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                        return (R) caller.call(copyOf);
                    } catch (IllegalAccessException e2) {
                        throw new IllegalCallableAccessException(e2);
                    }
                } else {
                    Caller<?> defaultCaller = getDefaultCaller();
                    if (defaultCaller != null) {
                        try {
                            return (R) defaultCaller.call(absentArguments);
                        } catch (IllegalAccessException e3) {
                            throw new IllegalCallableAccessException(e3);
                        }
                    } else {
                        throw new KotlinReflectionInternalError("This callable does not support a default call: " + getDescriptor());
                    }
                }
            }
        }

        @Override // kotlin.reflect.KAnnotatedElement
        public List<Annotation> getAnnotations() {
            List<Annotation> invoke = this._annotations.invoke();
            Intrinsics.checkNotNullExpressionValue(invoke, "invoke(...)");
            return invoke;
        }

        public abstract Caller<?> getCaller();

        public abstract KDeclarationContainerImpl getContainer();

        public abstract Caller<?> getDefaultCaller();

        public abstract CallableMemberDescriptor getDescriptor();

        @Override // kotlin.reflect.KCallable
        public List<KParameter> getParameters() {
            ArrayList<KParameter> invoke = this._parameters.invoke();
            Intrinsics.checkNotNullExpressionValue(invoke, "invoke(...)");
            return invoke;
        }

        @Override // kotlin.reflect.KCallable
        public KType getReturnType() {
            KTypeImpl invoke = this._returnType.invoke();
            Intrinsics.checkNotNullExpressionValue(invoke, "invoke(...)");
            return invoke;
        }

        @Override // kotlin.reflect.KCallable
        public List<KTypeParameter> getTypeParameters() {
            List<KTypeParameterImpl> invoke = this._typeParameters.invoke();
            Intrinsics.checkNotNullExpressionValue(invoke, "invoke(...)");
            return invoke;
        }

        @Override // kotlin.reflect.KCallable
        public KVisibility getVisibility() {
            DescriptorVisibility visibility = getDescriptor().getVisibility();
            Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
            return UtilKt.toKVisibility(visibility);
        }

        @Override // kotlin.reflect.KCallable
        public boolean isAbstract() {
            if (getDescriptor().getModality() == Modality.ABSTRACT) {
                return true;
            }
            return false;
        }

        public final boolean isAnnotationConstructor() {
            if (!Intrinsics.areEqual(getName(), "<init>") || !getContainer().getJClass().isAnnotation()) {
                return false;
            }
            return true;
        }

        public abstract boolean isBound();

        @Override // kotlin.reflect.KCallable
        public boolean isFinal() {
            if (getDescriptor().getModality() == Modality.FINAL) {
                return true;
            }
            return false;
        }

        @Override // kotlin.reflect.KCallable
        public boolean isOpen() {
            if (getDescriptor().getModality() == Modality.OPEN) {
                return true;
            }
            return false;
        }
    }
