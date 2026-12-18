inherit xcp-ng-rpm

# TODO: https://github.com/xcp-ng-rpms/xcp-ng-deps/pull/19
SRCREV = "6da320e072b8827bc68d96283c04b7279e5a9d9b"
RPM_BRANCH = "pcoval/ydi/9/master"

RDEPENDS = " \
xcp-ng-release \
xcp-ng-config \
kernel \
blktap \
grub \
guest-templates-json \
kexec-tools \
varstored \
vcputune \
vncterm \
xapi \
xo-lite \
xsconsole \
xcp-ng-pv-tools \
xcp-ng-xapi-plugins \
xcp-featured \
xen-crashdump-analyser \
xenserver-status-report \
"

# pulls qemu, not yet on aarch64
RDEPENDS:remove:aarch64 = "vncterm"
