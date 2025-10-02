"""
Cliente de escritorio escrito en Python con Tkinter para consumir el microservicio
de semillas. Este cliente demuestra cómo interactuar con la API REST para
realizar las operaciones CRUD y listar con filtros. Cada caso de uso se
representa en una ventana separada, accesible desde el menú principal.
"""

import json
import tkinter as tk
from tkinter import ttk, messagebox
from datetime import datetime

import requests

BASE_URL = "http://localhost:8080/api/v1/semillas"


def show_error(title: str, message: str):
    messagebox.showerror(title, message)


def create_semilla_window():
    win = tk.Toplevel()
    win.title("Crear Semilla")
    win.geometry("400x400")

    # Labels and entries
    labels = ["Código", "Nombre", "Precio", "Stock", "Tipo de Semilla",
              "% Germinación", "Fecha Ingreso (YYYY-MM-DDTHH:MM:SS)", "Proveedor NIT"]
    entries = []
    for i, label in enumerate(labels):
        tk.Label(win, text=label).grid(row=i, column=0, sticky="w", padx=5, pady=5)
        entry = tk.Entry(win, width=30)
        entry.grid(row=i, column=1, padx=5, pady=5)
        entries.append(entry)

    def enviar():
        data = {
            "codigo": entries[0].get().strip(),
            "nombre": entries[1].get().strip(),
            "precio": float(entries[2].get() or 0),
            "stock": int(entries[3].get() or 0),
            "tipoSemilla": entries[4].get().strip(),
            "porcentajeGerminacion": float(entries[5].get() or 0),
            "fechaIngreso": entries[6].get().strip(),
            "proveedorNit": entries[7].get().strip()
        }
        try:
            # Convert date to ISO; leave as string otherwise
            if isinstance(data["fechaIngreso"], str) and data["fechaIngreso"]:
                # validate format
                try:
                    datetime.fromisoformat(data["fechaIngreso"])
                except ValueError:
                    show_error("Formato fecha incorrecto", "La fecha debe tener formato ISO 8601, por ejemplo 2025-10-01T10:30:00")
                    return
            response = requests.post(BASE_URL, json=data, timeout=5)
            if response.status_code == 201:
                messagebox.showinfo("Éxito", "Semilla creada correctamente")
                win.destroy()
            else:
                try:
                    err = response.json().get("message", response.text)
                except Exception:
                    err = response.text
                show_error("Error al crear", err)
        except Exception as e:
            show_error("Error", str(e))

    tk.Button(win, text="Crear", command=enviar, bg="#4CAF50", fg="white").grid(row=len(labels), column=0, columnspan=2, pady=10)


def search_semilla_window():
    win = tk.Toplevel()
    win.title("Buscar Semilla")
    win.geometry("350x200")

    tk.Label(win, text="Código").grid(row=0, column=0, padx=5, pady=5)
    codigo_entry = tk.Entry(win, width=25)
    codigo_entry.grid(row=0, column=1, padx=5, pady=5)

    result_text = tk.Text(win, height=6, width=40, state=tk.DISABLED)
    result_text.grid(row=2, column=0, columnspan=2, padx=5, pady=10)

    def buscar():
        codigo = codigo_entry.get().strip()
        if not codigo:
            show_error("Dato requerido", "Debe ingresar el código de la semilla")
            return
        try:
            response = requests.get(f"{BASE_URL}/{codigo}", timeout=5)
            if response.status_code == 200:
                sem = response.json()
                result_text.config(state=tk.NORMAL)
                result_text.delete(1.0, tk.END)
                result_text.insert(tk.END, json.dumps(sem, indent=2, ensure_ascii=False))
                result_text.config(state=tk.DISABLED)
            else:
                try:
                    err = response.json().get("message", response.text)
                except Exception:
                    err = response.text
                show_error("No encontrado", err)
        except Exception as e:
            show_error("Error", str(e))

    tk.Button(win, text="Buscar", command=buscar, bg="#2196F3", fg="white").grid(row=1, column=0, columnspan=2, pady=5)


def update_semilla_window():
    win = tk.Toplevel()
    win.title("Actualizar Semilla")
    win.geometry("400x420")
    labels = ["Código", "Nombre", "Precio", "Stock", "Tipo de Semilla",
              "% Germinación", "Fecha Ingreso (YYYY-MM-DDTHH:MM:SS)", "Proveedor NIT"]
    entries = []
    for i, label in enumerate(labels):
        tk.Label(win, text=label).grid(row=i, column=0, sticky="w", padx=5, pady=5)
        entry = tk.Entry(win, width=30)
        entry.grid(row=i, column=1, padx=5, pady=5)
        entries.append(entry)

    def actualizar():
        data = {
            "codigo": entries[0].get().strip(),
            "nombre": entries[1].get().strip(),
            "precio": float(entries[2].get() or 0),
            "stock": int(entries[3].get() or 0),
            "tipoSemilla": entries[4].get().strip(),
            "porcentajeGerminacion": float(entries[5].get() or 0),
            "fechaIngreso": entries[6].get().strip(),
            "proveedorNit": entries[7].get().strip()
        }
        codigo = data["codigo"]
        if not codigo:
            show_error("Dato requerido", "Debe ingresar el código a actualizar")
            return
        try:
            if data["fechaIngreso"]:
                try:
                    datetime.fromisoformat(data["fechaIngreso"])
                except ValueError:
                    show_error("Formato incorrecto", "La fecha debe tener formato ISO 8601")
                    return
            response = requests.put(f"{BASE_URL}/{codigo}", json=data, timeout=5)
            if response.status_code == 200:
                messagebox.showinfo("Éxito", "Semilla actualizada correctamente")
                win.destroy()
            else:
                try:
                    err = response.json().get("message", response.text)
                except Exception:
                    err = response.text
                show_error("Error al actualizar", err)
        except Exception as e:
            show_error("Error", str(e))

    tk.Button(win, text="Actualizar", command=actualizar, bg="#FFC107", fg="black").grid(row=len(labels), column=0, columnspan=2, pady=10)


def delete_semilla_window():
    win = tk.Toplevel()
    win.title("Eliminar Semilla")
    win.geometry("300x150")
    tk.Label(win, text="Código").grid(row=0, column=0, padx=5, pady=5)
    codigo_entry = tk.Entry(win, width=20)
    codigo_entry.grid(row=0, column=1, padx=5, pady=5)

    def eliminar():
        codigo = codigo_entry.get().strip()
        if not codigo:
            show_error("Dato requerido", "Debe ingresar el código a eliminar")
            return
        if messagebox.askyesno("Confirmar", f"¿Está seguro de eliminar la semilla {codigo}?"):
            try:
                response = requests.delete(f"{BASE_URL}/{codigo}", timeout=5)
                if response.status_code == 204:
                    messagebox.showinfo("Éxito", "Semilla eliminada correctamente")
                    win.destroy()
                else:
                    try:
                        err = response.json().get("message", response.text)
                    except Exception:
                        err = response.text
                    show_error("Error al eliminar", err)
            except Exception as e:
                show_error("Error", str(e))

    tk.Button(win, text="Eliminar", command=eliminar, bg="#F44336", fg="white").grid(row=1, column=0, columnspan=2, pady=10)


def list_semillas_window():
    win = tk.Toplevel()
    win.title("Listar Semillas")
    win.geometry("700x400")

    # Filter inputs
    tk.Label(win, text="Tipo").grid(row=0, column=0, padx=5, pady=5)
    tipo_entry = tk.Entry(win, width=15)
    tipo_entry.grid(row=0, column=1, padx=5, pady=5)

    tk.Label(win, text="Germinación mínima").grid(row=0, column=2, padx=5, pady=5)
    germ_entry = tk.Entry(win, width=10)
    germ_entry.grid(row=0, column=3, padx=5, pady=5)

    tk.Label(win, text="Desde (YYYY-MM-DDTHH:MM:SS)").grid(row=1, column=0, padx=5, pady=5)
    desde_entry = tk.Entry(win, width=20)
    desde_entry.grid(row=1, column=1, padx=5, pady=5)

    tk.Label(win, text="Hasta (YYYY-MM-DDTHH:MM:SS)").grid(row=1, column=2, padx=5, pady=5)
    hasta_entry = tk.Entry(win, width=20)
    hasta_entry.grid(row=1, column=3, padx=5, pady=5)

    # Treeview to display results
    columns = ("codigo", "nombre", "precio", "stock", "tipo", "germinacion", "fechaIngreso", "proveedor")
    tree = ttk.Treeview(win, columns=columns, show="headings")
    for col in columns:
        tree.heading(col, text=col)
        tree.column(col, width=90, anchor="center")
    tree.grid(row=3, column=0, columnspan=4, sticky="nsew", padx=5, pady=5)

    # scrollbars
    scrollbar_y = ttk.Scrollbar(win, orient="vertical", command=tree.yview)
    tree.configure(yscrollcommand=scrollbar_y.set)
    scrollbar_y.grid(row=3, column=4, sticky="ns")

    def listar():
        params = {}
        if tipo_entry.get().strip():
            params["tipo"] = tipo_entry.get().strip()
        if germ_entry.get().strip():
            try:
                float(germ_entry.get())
                params["germinacionMin"] = germ_entry.get().strip()
            except ValueError:
                show_error("Formato incorrecto", "La germinación mínima debe ser un número")
                return
        if desde_entry.get().strip():
            try:
                datetime.fromisoformat(desde_entry.get().strip())
                params["desde"] = desde_entry.get().strip()
            except ValueError:
                show_error("Formato incorrecto", "La fecha 'desde' debe tener formato ISO 8601")
                return
        if hasta_entry.get().strip():
            try:
                datetime.fromisoformat(hasta_entry.get().strip())
                params["hasta"] = hasta_entry.get().strip()
            except ValueError:
                show_error("Formato incorrecto", "La fecha 'hasta' debe tener formato ISO 8601")
                return
        try:
            response = requests.get(BASE_URL, params=params, timeout=5)
            if response.status_code == 200:
                semillas = response.json()
                # clear tree
                for item in tree.get_children():
                    tree.delete(item)
                for sem in semillas:
                    tree.insert("", tk.END, values=(
                        sem["codigo"], sem["nombre"], sem["precio"], sem["stock"],
                        sem["tipoSemilla"], sem["porcentajeGerminacion"], sem["fechaIngreso"], sem["proveedorNit"]
                    ))
            else:
                try:
                    err = response.json().get("message", response.text)
                except Exception:
                    err = response.text
                show_error("Error al listar", err)
        except Exception as e:
            show_error("Error", str(e))

    tk.Button(win, text="Listar", command=listar, bg="#9C27B0", fg="white").grid(row=2, column=0, columnspan=4, pady=5)


def about_window():
    win = tk.Toplevel()
    win.title("Acerca de")
    win.geometry("350x200")
    info = (
        "Inventario Agrícola V2 - Microservicio de Semillas\n\n"
        "Proyecto realizado por: \n"
        "- Nombre 1\n"
        "- Nombre 2\n"
        "- Nombre 3\n\n"
        "Cliente en Python Tkinter para el segundo taller de microservicios."
    )
    tk.Label(win, text=info, justify="left").pack(padx=10, pady=10)


def main():
    root = tk.Tk()
    root.title("Inventario Agrícola V2 - Cliente")
    root.geometry("500x300")

    menubar = tk.Menu(root)

    operaciones_menu = tk.Menu(menubar, tearoff=0)
    operaciones_menu.add_command(label="Crear", command=create_semilla_window)
    operaciones_menu.add_command(label="Buscar", command=search_semilla_window)
    operaciones_menu.add_command(label="Actualizar", command=update_semilla_window)
    operaciones_menu.add_command(label="Eliminar", command=delete_semilla_window)
    operaciones_menu.add_command(label="Listar", command=list_semillas_window)
    menubar.add_cascade(label="Operaciones", menu=operaciones_menu)

    ayuda_menu = tk.Menu(menubar, tearoff=0)
    ayuda_menu.add_command(label="Acerca de...", command=about_window)
    menubar.add_cascade(label="Ayuda", menu=ayuda_menu)

    root.config(menu=menubar)
    tk.Label(root, text="Cliente Inventario Agrícola V2", font=("Helvetica", 16)).pack(pady=50)
    tk.mainloop()


if __name__ == "__main__":
    main()