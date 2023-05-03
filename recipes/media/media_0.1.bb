inherit autotools pkgconfig

DESCRIPTION = "media"

LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"

FILESPATH =+ "${WORKSPACE}:"
SRC_URI = "file://hardware/qcom/media/"
SRC_URI  += "file://msm8953-version.sh"

S = "${WORKDIR}/hardware/qcom/media"

DEPENDS += "libcutils"

PACKAGECONFIG ?= "glib ${@bb.utils.contains('MACHINE_FEATURES', 'perceptual-quantization', 'pq', '', d)} ${@bb.utils.contains('MACHINE_FEATURES', 'vqzip', 'vqzip', '', d)} ${@bb.utils.contains('DISTRO_FEATURES', 'qti-video-encoder', 'mm-venc', '', d)} ${@bb.utils.contains('DISTRO_FEATURES', 'qti-video-decoder', 'mm-vdec', '', d)} ${@bb.utils.contains('MACHINE_FEATURES', 'ubwc', 'ubwc', '', d)} ion ${@bb.utils.contains('MACHINE_FEATURES', 'hypervisor', 'hypervisor', '', d)}"

PACKAGECONFIG[mm-venc] = ", --disable-venc"
PACKAGECONFIG[mm-vdec] = ", --disable-vdec"
PACKAGECONFIG[glib]    = "--enable-use-glib, --disable-use-glib"
PACKAGECONFIG[media-extensions] = "--enable-target-uses-media-extensions, --disable-target-uses-media-extensions"
PACKAGECONFIG[pq]      = "--enable-targets-that-support-pq,  --disable-targets-that-support-pq"
PACKAGECONFIG[ubwc]    = "--enable-is-ubwc-supported, --disable-is-ubwc-supported"
PACKAGECONFIG[ion]     = "--enable-target-uses-ion, --disable-target-uses-ion"
PACKAGECONFIG[master-side-cp] = "--enable-master-side-cp-target-list, --disable-master-side-cp-target-list"

RDEPENDS:${PN} = "libbase libcutils binder libion expat"

MAJOR_KV = "${@d.getVar('PREFERRED_VERSION_linux-msm', True)}"

# configure features

FILES:${PN}-dbg  = "${libdir}/.debug/*"
FILES:${PN}      = "${libdir}/*.so ${libdir}/*.so.* ${libdir}/*.so.*.*.* ${sysconfdir}/* ${bindir}/* ${libdir}/pkgconfig/*"
FILES:${PN}-dev  = "${libdir}/*.la ${includedir}"
do_install:append() {
    oe_runmake DESTDIR="${D}/" LIBVER="${LV}" install
    mkdir -p ${D}${includedir}/mm-core
    mkdir -p ${D}${includedir}/libstagefrighthw
    install -m 0644 ${S}/mm-core/inc/*.h ${D}${includedir}/mm-core
    install -m 0644 ${S}/libstagefrighthw/*.h ${D}${includedir}/libstagefrighthw
}

do_install:append_apq8053() {
    install -m 0755 ${WORKDIR}/msm8953-version.sh -D ${D}${sysconfdir}/init.d/msm8953-version.sh
}

pkg_postinst:${PN}_apq8053 () {
    [ -n "$D" ] && OPT="-r $D" || OPT="-s"
    # remove all rc.d-links potentially created from alternatives
    update-rc.d $OPT -f msm8953-version.sh remove
    update-rc.d $OPT msm8953-version.sh start 60 2 3 4 5 .
}

INSANE_SKIP:${PN} += "dev-so"
INSANE_SKIP:${PN} += "file-rdeps"
EXCLUDE_FROM_SHLIBS = "1"
