import React, { useEffect, useState } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { getUser, logout } from './api';
import { User, LogOut, Calendar, Shield, Mail } from 'lucide-react';

const Profile: React.FC = () => {
  const { id } = useParams<{ id: string }>();
  const [userData, setUserData] = useState<any>(null);
  const [error, setError] = useState('');
  const navigate = useNavigate();

  useEffect(() => {
    if (id) {
      getUser(id)
        .then((data) => setUserData(data))
        .catch(() => setError('No se pudieron cargar los datos del perfil'));
    }
  }, [id]);

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  if (error) {
    return (
      <div className="min-h-screen flex items-center justify-center bg-slate-100">
        <div className="bg-red-50 text-red-500 p-6 rounded-lg shadow-sm">
          {error}
        </div>
      </div>
    );
  }

  if (!userData) {
    return (
      <div className="min-h-screen flex items-center justify-center bg-slate-100">
        <div className="animate-pulse text-brand-500 font-medium">Cargando...</div>
      </div>
    );
  }

  return (
    <div className="min-h-screen bg-slate-100 p-8">
      <div className="max-w-2xl mx-auto">
        <div className="flex justify-between items-center mb-8">
          <h1 className="text-3xl font-bold text-slate-800">Perfil</h1>
          <button
            onClick={handleLogout}
            className="flex items-center text-slate-600 hover:text-red-500 transition-colors"
          >
            <LogOut size={20} className="mr-2" />
            Cerrar Sesión
          </button>
        </div>

        <div className="bg-white rounded-xl shadow-sm overflow-hidden">
          <div className="bg-brand-500 p-8 flex flex-col items-center">
            <div className="bg-white p-4 rounded-full shadow-md mb-4">
              <User size={48} className="text-brand-500" />
            </div>
            <h2 className="text-2xl font-bold text-white">{userData.username}</h2>
            <p className="text-brand-100">{userData.email}</p>
          </div>

          <div className="p-8">
            <h3 className="text-lg font-semibold text-slate-800 mb-6 border-b pb-2">Detalles de la Cuenta</h3>
            
            <div className="space-y-6">
              <div className="flex items-center">
                <div className="bg-slate-50 p-3 rounded-lg mr-4">
                  <User className="text-slate-500" size={24} />
                </div>
                <div>
                  <p className="text-sm text-slate-500">ID de Usuario</p>
                  <p className="font-medium text-slate-800">{userData.userId}</p>
                </div>
              </div>

              <div className="flex items-center">
                <div className="bg-slate-50 p-3 rounded-lg mr-4">
                  <Mail className="text-slate-500" size={24} />
                </div>
                <div>
                  <p className="text-sm text-slate-500">Dirección de Correo</p>
                  <p className="font-medium text-slate-800">{userData.email}</p>
                </div>
              </div>

              <div className="flex items-center">
                <div className="bg-slate-50 p-3 rounded-lg mr-4">
                  <Shield className="text-slate-500" size={24} />
                </div>
                <div>
                  <p className="text-sm text-slate-500">Rol</p>
                  <p className="font-medium text-slate-800">{userData.role}</p>
                </div>
              </div>

              <div className="flex items-center">
                <div className="bg-slate-50 p-3 rounded-lg mr-4">
                  <Calendar className="text-slate-500" size={24} />
                </div>
                <div>
                  <p className="text-sm text-slate-500">Miembro desde</p>
                  <p className="font-medium text-slate-800">
                    {new Date(userData.createdAt || userData.createAt).toLocaleDateString('es-ES', {
                      year: 'numeric',
                      month: 'long',
                      day: 'numeric'
                    })}
                  </p>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default Profile;
