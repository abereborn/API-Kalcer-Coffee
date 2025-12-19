document.addEventListener("DOMContentLoaded", () => {
  const logoutBtn = document.getElementById("logoutBtn");
  const logoutPopup = document.getElementById("logoutPopup");
  const confirmLogout = document.getElementById("confirmLogout");
  const cancelLogout = document.getElementById("cancelLogout");
  const successOverlay = document.getElementById("successOverlay");

  const modal = document.getElementById("pegawaiModal");
  const form = document.getElementById("pegawaiForm");
  const title = document.getElementById("modalTitle");

  window.openAddModal = function () {
    title.innerText = "Tambah Pegawai";
    form.action = "/admin/pegawai/add";
    form.reset();
    document.getElementById("pegawaiId").value = "";
    modal.style.display = "flex";
  };

  window.openEditModal = function (btn) {
    title.innerText = "Edit Pegawai";
    form.action = "/admin/pegawai/update";

    document.getElementById("pegawaiId").value = btn.dataset.id;
    document.getElementById("nama").value = btn.dataset.nama;
    document.getElementById("jabatan").value = btn.dataset.jabatan;
    document.getElementById("umur").value = btn.dataset.umur;
    document.getElementById("domisili").value = btn.dataset.domisili;
    document.getElementById("status").value = btn.dataset.status;

    modal.style.display = "flex";
  };

  window.closeModal = function () {
    modal.style.display = "none";
  };
  // ================= LOGOUT POPUP =================
  if (!logoutBtn || !logoutPopup) {
    console.error("Elemen popup logout tidak ditemukan!");
    return;
  }

  logoutBtn.addEventListener("click", () => {
    logoutPopup.style.display = "flex";
  });

  cancelLogout.addEventListener("click", () => {
    logoutPopup.style.display = "none";
  });

  confirmLogout.addEventListener("click", () => {
    window.location.href = "/login";
  });

  if (successOverlay) {
    setTimeout(() => {
      successOverlay.style.opacity = "0";
      setTimeout(() => successOverlay.remove(), 300);
    }, 2000);
  }
});
