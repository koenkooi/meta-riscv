require linux-mainline-common.inc
KERNEL_FEATURES_RISCV = ""

SUMMARY = "Beagle-V Ahead dev kernel recipe"

LIC_FILES_CHKSUM = "file://COPYING;md5=6bc538ed5bd9a7fc9398086aedcd7e46"
KERNEL_VERSION_SANITY_SKIP = "1"

SRCREV_kernel = "8ac42a63c561a8b4cccfe84ed8b97bb057e6ffae"

BRANCH_kernel = "linux-6.17.y"
LINUX_VERSION ?= "6.17.8"

SRC_URI = " \
    git://git.kernel.org/pub/scm/linux/kernel/git/stable/linux.git;protocol=https;branch=${BRANCH_kernel};name=kernel \
    file://0001-dt-bindings-reset-Add-T-HEAD-TH1520-SoC-Reset-Contro.patch \
    file://0002-riscv-dts-thead-th1520-Add-IMG-BXM-4-64-GPU-node.patch \
    file://0003-dt-bindings-usb-Add-T-HEAD-TH1520-USB-controller.patch \
    file://0004-usb-dwc3-add-T-HEAD-TH1520-usb-driver.patch \
    file://0005-riscv-dts-thead-Add-TH1520-USB-nodes.patch \
    file://0006-riscv-dts-enable-USB-on-beaglev.patch \
    file://0007-riscv-dts-th1520-beaglev-ahead-set-default-triggers-.patch \
    file://0008-riscv-dts-merge-in-openbeagle-dts-changes.patch \
    file://0009-dt-bindings-reset-thead-th1520-reset-add-more-VOSYS-.patch \
    file://0010-reset-th1520-add-resets-for-display-pipeline.patch \
    file://0011-dt-bindings-reset-thead-th1520-reset-Remove-non-VO-s.patch \
    file://0012-dt-bindings-reset-thead-th1520-reset-Add-controllers.patch \
    file://0013-reset-th1520-Prepare-for-supporting-multiple-control.patch \
    file://0014-reset-th1520-Support-reset-controllers-in-more-subsy.patch \
    file://0015-riscv-dts-thead-Add-reset-controllers-of-more-subsys.patch \
    file://defconfig \
    file://extlinux.conf \
   "

COMPATIBLE_MACHINE = "(beaglev-ahead)"

DEPENDS += "e2fsprogs-native"

