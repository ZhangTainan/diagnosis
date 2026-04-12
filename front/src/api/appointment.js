import axios from "./axios-instance";

export function list(page, size, keyword) {
  return axios.get("/appointment/list", {
    params: {
      page,
      size,
      keyword,
    },
  });
}
export function listByDoctor(page, size, keyword, doctorId) {
  return axios.get("/appointment/listByDoctor", {
    params: {
      page,
      size,
      keyword,
      doctorId,
    },
  });
}
export function listByPatient(page, size, keyword, patientId) {
  return axios.get("/appointment/listByPatient", {
    params: {
      page,
      size,
      keyword,
      patientId,
    },
  });
}

export function get(id, number) {
  return axios.get("/appointment/get", {
    params: {
      id,
      number,
    },
  });
}

export function add(data) {
  return axios.post("/appointment/add", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function update(data) {
  return axios.patch("/appointment/update", data, {
    headers: {
      "Content-Type": "application/json",
    },
  });
}

export function del(id) {
  return axios.delete("/appointment/delete", {
    params: {
      id,
    },
  });
}