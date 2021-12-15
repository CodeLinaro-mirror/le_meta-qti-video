inherit linux-kernel-base

DESCRIPTION = "QTI Video driver"
LICENSE = "GPL-2.0+"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/GPL-2.0;md5=801f80980d171dd6425610833a22dbe6"

PR = "r0"

DEPENDS = "bc-native rsync-native mmrm-kernel"

do_configure[depends] += "virtual/kernel:do_shared_workdir"

FILESPATH =+ "${WORKSPACE}:"
SRC_URI = "file://vendor/qcom/opensource/video-driver/"

S = "${WORKDIR}/vendor/qcom/opensource/video-driver/"

EXTRA_OEMAKE += "TARGET_SUPPORT=${BASEMACHINE}"

# Disable parallel make
PARALLEL_MAKE = "-j1"

do_compile() {
    cd ${WORKSPACE}/kernel-${PREFERRED_VERSION_linux-msm}/kernel_platform  && \
    BUILD_CONFIG=msm-kernel/build.config.${BASEMACHINE} \
    EXT_MODULES=../../vendor/qcom/opensource/video-driver/ \
    ROOTDIR=${WORKSPACE}/ \
    MODULE_OUT=${WORKDIR}/vendor/qcom/opensource/video-driver \
    OUT_DIR=${WORKSPACE}/kernel-${PREFERRED_VERSION_linux-msm}/out/${BASEMACHINE}/ \
    KERNEL_UAPI_HEADERS_DIR=${STAGING_KERNEL_BUILDDIR} \
    INSTALL_MODULE_HEADERS=1 \
    ./build/build_module.sh \
    KBUILD_EXTRA_SYMBOLS=${STAGING_LIBDIR}/modules/mmrm-driver/Module.symvers
}

do_install() {
    install -d ${D}/usr/lib/modules/
    install -m 0755 ${WORKDIR}/vendor/qcom/opensource/video-driver/msm_video.ko -D ${D}${libdir}/modules/msm_video.ko
    install -m 0755 ${STAGING_KERNEL_BUILDDIR}/usr/include/vidc/media/v4l2_vidc_extensions.h -D ${D}/usr/include/vidc/media/v4l2_vidc_extensions.h
}

FILES_${PN} += "${libdir}/modules/*"
FILES_${PN}-dev += "/usr/include/*"
