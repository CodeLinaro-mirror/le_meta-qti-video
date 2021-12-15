inherit linux-kernel-base

DESCRIPTION = "QTI Video driver"
LICENSE = "GPL-2.0+"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/GPL-2.0;md5=801f80980d171dd6425610833a22dbe6"

PR = "r0"

DEPENDS = "bc-native rsync-native"

do_configure[depends] += "virtual/kernel:do_shared_workdir"

FILESPATH =+ "${WORKSPACE}:"
SRC_URI = "file://vendor/qcom/opensource/mmrm-driver/"

S = "${WORKDIR}/vendor/qcom/opensource/mmrm-driver/"

EXTRA_OEMAKE += "TARGET_SUPPORT=${BASEMACHINE}"

# Disable parallel make
PARALLEL_MAKE = "-j1"

do_compile() {
    cd ${WORKSPACE}/kernel-${PREFERRED_VERSION_linux-msm}/kernel_platform  && \
    BUILD_CONFIG=msm-kernel/build.config.${BASEMACHINE} \
    EXT_MODULES=../../vendor/qcom/opensource/mmrm-driver/ \
    ROOTDIR=${WORKSPACE}/ \
    MODULE_OUT=${WORKDIR}/vendor/qcom/opensource/mmrm-driver \
    OUT_DIR=${WORKSPACE}/kernel-${PREFERRED_VERSION_linux-msm}/out/${BASEMACHINE}/ \
    KERNEL_UAPI_HEADERS_DIR=${STAGING_KERNEL_BUILDDIR} \
    ./build/build_module.sh
}

do_install() {
    install -m 0755 ${WORKDIR}/vendor/qcom/opensource/mmrm-driver/driver/msm-mmrm.ko -D ${D}${libdir}/modules/mmrm-driver/msm-mmrm.ko
    install -m 0755 ${WORKDIR}/vendor/qcom/opensource/mmrm-driver/Module.symvers -D ${D}${libdir}/modules/mmrm-driver/Module.symvers
}

FILES_${PN} += "${libdir}/modules/*"
