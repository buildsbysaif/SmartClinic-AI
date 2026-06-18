import React, { useEffect, useRef, useState } from 'react';
import { BrowserRouter as Router, Routes, Route, NavLink } from 'react-router-dom';
import { 
  LayoutDashboard, CalendarPlus, Activity, User, Stethoscope, 
  Bell, Search, Clock, ShieldCheck, AlertCircle, Sparkles,
  Users, BrainCircuit, Receipt, Settings, Server, CheckCircle2, TrendingUp,
  HeartPulse, Shield, Lock, Menu
} from 'lucide-react';

import toast, { Toaster } from 'react-hot-toast';
import BookingEngine from './pages/BookingEngine';

function App() {
  const searchInputRef = useRef(null);
  const [isSidebarOpen, setIsSidebarOpen] = useState(true);
  const [dbLatency, setDbLatency] = useState(12);
  const [serverLoad, setServerLoad] = useState(100);

  useEffect(() => {
    const handleKeyDown = (e) => {
      if ((e.ctrlKey || e.metaKey) && e.key === 'k') {
        e.preventDefault();
        searchInputRef.current?.focus();
      }
    };
    window.addEventListener('keydown', handleKeyDown);
    return () => window.removeEventListener('keydown', handleKeyDown);
  }, []);

  useEffect(() => {
    const interval = setInterval(() => {
      setDbLatency(Math.floor(Math.random() * 16) + 8);
      setServerLoad(Math.floor(Math.random() * 8) + 92);
    }, 3000);
    return () => clearInterval(interval);
  }, []);

  const handleFeatureClick = (featureName) => {
    toast(`${featureName} module is restricted in this demo environment. Pending microservice integration.`, {
      icon: '🔒',
      style: { borderRadius: '10px', background: '#1e293b', color: '#f8fafc', border: '1px solid #334155' },
    });
  };

  const handleExportCSV = () => {
    const headers = ['Patient', 'Extracted Symptoms', 'AI Priority', 'Routed Specialist'];
    const data = [
      ['A. Sharma', 'Severe chest pressure, radiating arm pain', 'CRITICAL', 'Cardiology Dept.'],
      ['R. Gupta', 'Persistent migraine, light sensitivity', 'HIGH', 'Neurology Dept.'],
      ['M. Singh', 'Seasonal rash on forearms, minor itching', 'ROUTINE', 'Dermatology Dept.']
    ];
    
    const csvContent = [
      headers.join(','),
      ...data.map(row => `"${row[0]}","${row[1]}","${row[2]}","${row[3]}"`)
    ].join('\n');

    const blob = new Blob([csvContent], { type: 'text/csv;charset=utf-8;' });
    const link = document.createElement('a');
    const url = URL.createObjectURL(blob);
    link.setAttribute('href', url);
    link.setAttribute('download', 'AI_Triage_Queue_Export_2026.csv');
    link.style.visibility = 'hidden';
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    
    toast.success('Triage Data exported as CSV securely.', {
        style: { background: '#10b981', color: '#fff' }
    });
  };
  
  const navItemClass = ({ isActive }) => 
    `flex items-center py-3 rounded-xl transition-all duration-150 group ${isSidebarOpen ? 'px-4' : 'justify-center px-0'} ${
      isActive 
        ? 'bg-brand-500/10 text-brand-400 border border-brand-500/20 shadow-[0_0_15px_rgba(34,197,94,0.1)]' 
        : 'text-slate-400 hover:bg-slate-900 hover:text-slate-200 border border-transparent'
    }`;

  return (
    <Router>
      <>
        <Toaster position="top-right" containerStyle={{ zIndex: 999999 }} />

        <div className="flex h-screen font-sans selection:bg-brand-100 selection:text-brand-900">
          
          {/* OPTIMIZATION: duration-150 ease-out makes the snap instantly responsive */}
          <aside className={`${isSidebarOpen ? 'w-72' : 'w-20'} bg-slate-950 text-slate-300 flex flex-col relative z-30 shadow-2xl flex-shrink-0 transition-all duration-150 ease-out`}>
            
            <div className={`h-20 flex items-center border-b border-slate-800 bg-slate-950 ${isSidebarOpen ? 'px-8' : 'justify-center px-0'}`}>
              <div className="bg-gradient-to-br from-brand-400 to-brand-600 p-2 rounded-xl shadow-lg shadow-brand-500/20 flex-shrink-0">
                <Activity className="w-6 h-6 text-white" />
              </div>
              <span className={`text-xl font-bold tracking-tight text-white ml-3 transition-opacity duration-150 ${!isSidebarOpen && 'opacity-0 hidden'}`}>
                SmartClinic <span className="text-brand-400">AI</span>
              </span>
            </div>
            
            <nav className={`flex-1 py-6 space-y-6 overflow-y-auto custom-scrollbar overflow-x-hidden ${isSidebarOpen ? 'px-4' : 'px-2'}`}>
              <div>
                <p className={`px-4 text-[10px] font-bold text-slate-500 tracking-widest uppercase mb-3 ${!isSidebarOpen && 'hidden'}`}>Clinical Operations</p>
                <div className="space-y-1">
                  <NavLink to="/" className={navItemClass}>
                    <LayoutDashboard className="w-5 h-5 flex-shrink-0" />
                    <span className={`font-medium text-sm ml-3 whitespace-nowrap transition-opacity duration-150 ${!isSidebarOpen && 'opacity-0 hidden'}`}>Operations Center</span>
                  </NavLink>
                  <NavLink to="/book" className={navItemClass}>
                    <CalendarPlus className="w-5 h-5 flex-shrink-0" />
                    <span className={`font-medium text-sm ml-3 whitespace-nowrap transition-opacity duration-150 ${!isSidebarOpen && 'opacity-0 hidden'}`}>Schedule Consult</span>
                  </NavLink>
                  <NavLink to="/patients" className={navItemClass}>
                    <Users className="w-5 h-5 flex-shrink-0" />
                    <span className={`font-medium text-sm ml-3 whitespace-nowrap transition-opacity duration-150 ${!isSidebarOpen && 'opacity-0 hidden'}`}>Patient Directory</span>
                  </NavLink>
                </div>
              </div>

              <div>
                <p className={`px-4 text-[10px] font-bold text-slate-500 tracking-widest uppercase mb-3 ${!isSidebarOpen && 'hidden'}`}>Artificial Intelligence</p>
                <div className="space-y-1">
                  <NavLink to="/consultations" className={navItemClass}>
                    <Stethoscope className="w-5 h-5 flex-shrink-0" />
                    <span className={`font-medium text-sm ml-3 whitespace-nowrap transition-opacity duration-150 ${!isSidebarOpen && 'opacity-0 hidden'}`}>AI Medical Records</span>
                  </NavLink>
                  <NavLink to="/nlp-diagnostics" className={navItemClass}>
                    <BrainCircuit className="w-5 h-5 flex-shrink-0" />
                    <span className={`font-medium text-sm ml-3 whitespace-nowrap transition-opacity duration-150 ${!isSidebarOpen && 'opacity-0 hidden'}`}>NLP Diagnostics</span>
                  </NavLink>
                </div>
              </div>

              <div>
                <p className={`px-4 text-[10px] font-bold text-slate-500 tracking-widest uppercase mb-3 ${!isSidebarOpen && 'hidden'}`}>Administration</p>
                <div className="space-y-1">
                  <NavLink to="/billing" className={navItemClass}>
                    <Receipt className="w-5 h-5 flex-shrink-0" />
                    <span className={`font-medium text-sm ml-3 whitespace-nowrap transition-opacity duration-150 ${!isSidebarOpen && 'opacity-0 hidden'}`}>Billing & Invoices</span>
                  </NavLink>
                  <NavLink to="/settings" className={navItemClass}>
                    <Settings className="w-5 h-5 flex-shrink-0" />
                    <span className={`font-medium text-sm ml-3 whitespace-nowrap transition-opacity duration-150 ${!isSidebarOpen && 'opacity-0 hidden'}`}>System Settings</span>
                  </NavLink>
                </div>
              </div>
            </nav>

            <div className={`p-4 border-t border-slate-800 bg-slate-900/50 flex ${isSidebarOpen ? '' : 'justify-center'}`}>
              <div className="flex items-center group cursor-pointer w-full">
                <div className="relative flex-shrink-0">
                  <div className="w-10 h-10 rounded-full bg-slate-800 border-2 border-slate-700 flex items-center justify-center text-slate-300 group-hover:border-brand-500 transition-colors">
                    <User className="w-5 h-5" />
                  </div>
                  <div className="absolute bottom-0 right-0 w-3 h-3 bg-brand-500 border-2 border-slate-900 rounded-full animate-pulse-slow"></div>
                </div>
                <div className={`ml-3 overflow-hidden transition-opacity duration-150 ${!isSidebarOpen && 'opacity-0 hidden'}`}>
                  <p className="text-sm font-semibold text-white group-hover:text-brand-400 transition-colors whitespace-nowrap">MD Saif Sultan</p>
                  <p className="text-[11px] font-medium text-slate-500 uppercase tracking-wider whitespace-nowrap">System Admin</p>
                </div>
              </div>
            </div>
          </aside>

          {/* OPTIMIZATION: duration-150 ease-out on the main container */}
          <main className="flex-1 flex flex-col h-screen overflow-hidden relative bg-slate-50 transition-all duration-150 ease-out">
            
            <div className="absolute top-0 left-0 w-full h-full overflow-hidden pointer-events-none z-0">
              <div className="absolute top-[-10%] left-[-10%] w-96 h-96 bg-brand-400/15 rounded-full mix-blend-multiply filter blur-[100px] animate-pulse-slow"></div>
              <div className="absolute bottom-[-10%] right-[-5%] w-[500px] h-[500px] bg-indigo-400/10 rounded-full mix-blend-multiply filter blur-[100px]"></div>
            </div>

            <header className="h-20 bg-white/80 backdrop-blur-md border-b border-slate-200 flex items-center justify-between px-6 md:px-10 sticky top-0 z-20 shadow-sm">
              <div className="flex items-center">
                <button 
                  onClick={() => setIsSidebarOpen(!isSidebarOpen)} 
                  className="mr-4 p-2 text-slate-500 hover:text-brand-600 hover:bg-brand-50 rounded-lg transition-colors focus:outline-none focus:ring-2 focus:ring-brand-500/20"
                >
                  <Menu className="w-6 h-6" />
                </button>

                <div className="relative w-64 md:w-[400px]">
                  <Search className="absolute left-3 top-1/2 transform -translate-y-1/2 text-slate-400 w-4 h-4" />
                  <input 
                    ref={searchInputRef}
                    type="text" 
                    placeholder="Search appointments, doctors, or NLP records..." 
                    className="w-full pl-10 pr-4 py-2.5 bg-slate-100 border-transparent focus:bg-white focus:border-brand-500 focus:ring-2 focus:ring-brand-200 rounded-xl text-sm transition-all outline-none"
                  />
                </div>
              </div>

              <div className="flex items-center space-x-6">
                <button 
                  onClick={() => handleFeatureClick('Security Protocol Data')}
                  className="hidden md:flex items-center px-3 py-1.5 bg-emerald-50 border border-emerald-200 rounded-lg hover:bg-emerald-100 transition-colors cursor-pointer group"
                >
                  <span className="relative flex h-2 w-2 mr-2">
                    <span className="animate-ping absolute inline-flex h-full w-full rounded-full bg-emerald-400 opacity-75"></span>
                    <span className="relative inline-flex rounded-full h-2 w-2 bg-emerald-500 group-hover:bg-emerald-600"></span>
                  </span>
                  <span className="text-[10px] font-bold text-emerald-700 tracking-wider uppercase group-hover:text-emerald-800">System Secure</span>
                </button>

                <button 
                  onClick={() => handleFeatureClick('Notifications')} 
                  className="relative p-2 text-slate-400 hover:text-slate-600 transition-colors"
                >
                  <Bell className="w-5 h-5" />
                  <span className="absolute top-1 right-1 w-2.5 h-2.5 bg-red-500 rounded-full border-2 border-white"></span>
                </button>
                
                <div className="h-8 w-px bg-slate-200 hidden md:block"></div>
                
                <NavLink 
                  to="/book"
                  className="hidden md:flex items-center px-5 py-2.5 bg-slate-900 text-white text-sm font-medium rounded-xl hover:bg-brand-600 transition-all shadow-lg hover:shadow-brand-500/25"
                >
                  <Sparkles className="w-4 h-4 mr-2 text-brand-400" />
                  New AI Assessment
                </NavLink>
              </div>
            </header>

            <div className="flex-1 overflow-y-auto p-6 md:p-10 custom-scrollbar relative z-10">
              <div className="max-w-7xl mx-auto space-y-8 flex flex-col min-h-full">
                
                <div className="flex-grow">
                  <Routes>
                    <Route path="/" element={
                      <div className="space-y-8">
                        <div className="flex justify-between items-end">
                          <div>
                            <h1 className="text-3xl font-bold text-slate-900 tracking-tight">Operations Center</h1>
                            <p className="text-slate-500 mt-1 flex items-center text-sm">
                              <ShieldCheck className="w-4 h-4 mr-1 text-brand-500" />
                              End-to-end encryption active. NLP engine is online.
                            </p>
                          </div>
                          <div className="text-right hidden sm:block">
                            <p className="text-xs font-bold text-slate-400 uppercase tracking-wider mb-1">Current Date</p>
                            <p className="text-slate-800 font-medium bg-white px-4 py-2 rounded-lg border border-slate-200 shadow-sm">June 18, 2026</p>
                          </div>
                        </div>

                        <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
                          <div className="bg-white p-6 rounded-2xl shadow-sm border border-slate-200 hover:shadow-md transition-all">
                            <div className="flex justify-between items-start">
                              <div><p className="text-sm font-semibold text-slate-500">Total Consultations</p><h3 className="text-3xl font-bold text-slate-900 mt-2">1,284</h3></div>
                              <div className="p-3 bg-blue-50 text-blue-600 rounded-xl"><Users className="w-5 h-5" /></div>
                            </div>
                            <div className="mt-4 flex items-center text-sm"><TrendingUp className="w-4 h-4 text-brand-500 mr-1"/><span className="text-brand-600 font-medium">+12%</span><span className="text-slate-400 ml-2">this week</span></div>
                          </div>

                          <div className="bg-white p-6 rounded-2xl shadow-sm border border-slate-200 border-l-4 border-l-brand-500 hover:shadow-md transition-all">
                            <div className="flex justify-between items-start">
                              <div><p className="text-sm font-semibold text-slate-500">AI Routing Accuracy</p><h3 className="text-3xl font-bold text-slate-900 mt-2">99.4%</h3></div>
                              <div className="p-3 bg-brand-50 text-brand-600 rounded-xl"><BrainCircuit className="w-5 h-5" /></div>
                            </div>
                            <div className="mt-4 flex items-center text-sm"><CheckCircle2 className="w-4 h-4 text-brand-500 mr-1"/><span className="text-slate-500">Optimized by Java Backend</span></div>
                          </div>

                          <div className="bg-white p-6 rounded-2xl shadow-sm border border-slate-200 hover:shadow-md transition-all">
                            <div className="flex justify-between items-start">
                              <div><p className="text-sm font-semibold text-slate-500">Critical Cases (Live)</p><h3 className="text-3xl font-bold text-slate-900 mt-2">3</h3></div>
                              <div className="p-3 bg-red-50 text-red-600 rounded-xl"><AlertCircle className="w-5 h-5" /></div>
                            </div>
                            <div className="mt-4 flex items-center text-sm"><div className="w-2 h-2 rounded-full bg-red-500 mr-2 animate-pulse"/><span className="text-slate-500">Requires immediate attention</span></div>
                          </div>

                          <div className="bg-white p-6 rounded-2xl shadow-sm border border-slate-200 hover:shadow-md transition-all">
                            <div className="flex justify-between items-start">
                              <div><p className="text-sm font-semibold text-slate-500">Active Specialists</p><h3 className="text-3xl font-bold text-slate-900 mt-2">42</h3></div>
                              <div className="p-3 bg-indigo-50 text-indigo-600 rounded-xl"><Stethoscope className="w-5 h-5" /></div>
                            </div>
                            <div className="mt-4 flex items-center text-sm"><div className="w-2 h-2 rounded-full bg-brand-500 mr-2"/><span className="text-slate-500">Across 8 departments</span></div>
                          </div>
                        </div>

                        <div className="grid grid-cols-1 lg:grid-cols-3 gap-8">
                          <div className="col-span-1 lg:col-span-2 bg-white rounded-2xl shadow-sm border border-slate-200 flex flex-col">
                            <div className="px-6 py-5 border-b border-slate-100 flex justify-between items-center bg-slate-50/50 rounded-t-2xl">
                              <div>
                                <h2 className="text-lg font-bold text-slate-800">Live AI Triage Queue</h2>
                                <p className="text-xs text-slate-500 mt-0.5">Real-time NLP processing of incoming patient symptoms.</p>
                              </div>
                              <button onClick={handleExportCSV} className="text-sm bg-white border border-slate-200 hover:border-brand-500 text-slate-600 font-medium px-4 py-2 rounded-lg transition-colors shadow-sm">Export CSV</button>
                            </div>
                            <div className="overflow-x-auto">
                              <table className="w-full text-left border-collapse">
                                <thead>
                                  <tr className="bg-white text-slate-500 text-xs uppercase tracking-wider border-b border-slate-200">
                                    <th className="px-6 py-4 font-semibold whitespace-nowrap">Patient</th>
                                    <th className="px-6 py-4 font-semibold min-w-[250px]">Extracted Symptoms</th>
                                    <th className="px-6 py-4 font-semibold whitespace-nowrap">AI Priority</th>
                                    <th className="px-6 py-4 font-semibold whitespace-nowrap">Routed Specialist</th>
                                  </tr>
                                </thead>
                                <tbody className="divide-y divide-slate-100 text-sm bg-white">
                                  <tr className="hover:bg-slate-50 transition-colors">
                                    <td className="px-6 py-4 font-bold text-slate-800">A. Sharma</td>
                                    <td className="px-6 py-4 text-slate-600">Severe chest pressure, radiating arm pain</td>
                                    <td className="px-6 py-4"><span className="px-3 py-1 bg-red-100 text-red-700 font-bold rounded-full text-xs flex w-min items-center"><AlertCircle className="w-3 h-3 mr-1"/>CRITICAL</span></td>
                                    <td className="px-6 py-4 font-medium text-slate-700">Cardiology Dept.</td>
                                  </tr>
                                  <tr className="hover:bg-slate-50 transition-colors">
                                    <td className="px-6 py-4 font-bold text-slate-800">R. Gupta</td>
                                    <td className="px-6 py-4 text-slate-600">Persistent migraine, light sensitivity</td>
                                    <td className="px-6 py-4"><span className="px-3 py-1 bg-amber-100 text-amber-700 font-bold rounded-full text-xs flex w-min items-center"><Clock className="w-3 h-3 mr-1"/>HIGH</span></td>
                                    <td className="px-6 py-4 font-medium text-slate-700">Neurology Dept.</td>
                                  </tr>
                                  <tr className="hover:bg-slate-50 transition-colors">
                                    <td className="px-6 py-4 font-bold text-slate-800">M. Singh</td>
                                    <td className="px-6 py-4 text-slate-600">Seasonal rash on forearms, minor itching</td>
                                    <td className="px-6 py-4"><span className="px-3 py-1 bg-brand-100 text-brand-700 font-bold rounded-full text-xs flex w-min items-center"><CheckCircle2 className="w-3 h-3 mr-1"/>ROUTINE</span></td>
                                    <td className="px-6 py-4 font-medium text-slate-700">Dermatology Dept.</td>
                                  </tr>
                                </tbody>
                              </table>
                            </div>
                          </div>

                          <div className="col-span-1 bg-slate-900 rounded-2xl shadow-xl flex flex-col overflow-hidden relative border border-slate-800">
                            <div className="absolute top-0 right-0 w-32 h-32 bg-brand-500 rounded-full mix-blend-multiply filter blur-3xl opacity-20"></div>
                            <div className="px-6 py-5 border-b border-slate-800 flex justify-between items-center relative z-10">
                              <h2 className="text-lg font-bold text-white flex items-center"><Server className="w-5 h-5 mr-2 text-brand-400"/> System Telemetry</h2>
                              <div className="w-2 h-2 bg-brand-500 rounded-full animate-ping"></div>
                            </div>
                            <div className="p-6 space-y-6 relative z-10">
                              <div>
                                <div className="flex justify-between text-xs mb-2"><span className="text-slate-400 font-medium">Spring Boot Server Load</span><span className="text-brand-400 font-bold transition-all">{serverLoad}%</span></div>
                                <div className="w-full bg-slate-800 rounded-full h-1.5 overflow-hidden"><div className="bg-brand-400 h-1.5 rounded-full transition-all duration-1000 ease-in-out" style={{width: `${serverLoad}%`}}></div></div>
                              </div>
                              <div>
                                <div className="flex justify-between text-xs mb-2"><span className="text-slate-400 font-medium">MySQL Database Latency</span><span className={`${dbLatency > 18 ? 'text-red-400' : 'text-amber-400'} font-bold transition-colors`}>{dbLatency}ms</span></div>
                                <div className="w-full bg-slate-800 rounded-full h-1.5 overflow-hidden"><div className={`${dbLatency > 18 ? 'bg-red-400' : 'bg-amber-400'} h-1.5 rounded-full transition-all duration-1000 ease-in-out`} style={{width: `${(dbLatency / 30) * 100}%`}}></div></div>
                              </div>
                              <div>
                                <div className="flex justify-between text-xs mb-2"><span className="text-slate-400 font-medium">NLP Routing Confidence Score</span><span className="text-brand-400 font-bold">98.2%</span></div>
                                <div className="w-full bg-slate-800 rounded-full h-1.5"><div className="bg-brand-400 h-1.5 rounded-full" style={{width: '98%'}}></div></div>
                              </div>
                              
                              <div className="mt-8 pt-6 border-t border-slate-800">
                                <p className="text-[10px] uppercase tracking-widest font-bold text-slate-500 mb-3">Live Terminal Logs</p>
                                <div className="bg-slate-950 rounded-lg p-3 font-mono text-[10px] space-y-2 text-slate-400 h-24 overflow-hidden relative">
                                  <div className="absolute inset-0 bg-gradient-to-b from-transparent to-slate-950/80 pointer-events-none"></div>
                                  <p><span className="text-brand-400">[INFO]</span> Token generated for user ID: 8942</p>
                                  <p><span className="text-brand-400">[INFO]</span> NLP parsed "chest pain" - CARDIOLOGY</p>
                                  <p><span className="text-amber-400">[WARN]</span> OptimisticLockException prevented double booking.</p>
                                  <p className="animate-pulse"><span className="text-slate-500">_</span></p>
                                </div>
                              </div>
                            </div>
                          </div>
                        </div>

                        <div className="grid grid-cols-1 lg:grid-cols-2 gap-8">
                          <div className="bg-white p-6 rounded-2xl shadow-sm border border-slate-200">
                            <h2 className="text-lg font-bold text-slate-800 mb-4 flex items-center"><HeartPulse className="w-5 h-5 mr-2 text-slate-400" /> Department Workload</h2>
                            <div className="space-y-4">
                              <div>
                                <div className="flex justify-between text-sm mb-1"><span className="font-medium text-slate-700">Cardiology</span><span className="text-slate-500">85% Capacity</span></div>
                                <div className="w-full bg-slate-100 rounded-full h-2"><div className="bg-red-400 h-2 rounded-full" style={{width: '85%'}}></div></div>
                              </div>
                              <div>
                                <div className="flex justify-between text-sm mb-1"><span className="font-medium text-slate-700">Neurology</span><span className="text-slate-500">62% Capacity</span></div>
                                <div className="w-full bg-slate-100 rounded-full h-2"><div className="bg-blue-400 h-2 rounded-full" style={{width: '62%'}}></div></div>
                              </div>
                              <div>
                                <div className="flex justify-between text-sm mb-1"><span className="font-medium text-slate-700">Dermatology</span><span className="text-slate-500">30% Capacity</span></div>
                                <div className="w-full bg-slate-100 rounded-full h-2"><div className="bg-brand-400 h-2 rounded-full" style={{width: '30%'}}></div></div>
                              </div>
                            </div>
                          </div>

                          <div className="bg-white p-6 rounded-2xl shadow-sm border border-slate-200">
                            <h2 className="text-lg font-bold text-slate-800 mb-4">Priority On-Call Specialists</h2>
                            <div className="space-y-3">
                              <div className="flex items-center justify-between p-3 border border-slate-100 rounded-xl bg-slate-50/50 hover:bg-slate-50 transition-colors">
                                <div className="flex items-center">
                                  <div className="w-8 h-8 rounded-full bg-white border border-slate-200 flex items-center justify-center font-bold text-slate-600 text-xs mr-3">JD</div>
                                  <div><p className="text-sm font-bold text-slate-800">Dr. John Doe</p><p className="text-xs text-slate-500">Cardiologist</p></div>
                                </div>
                                <span className="px-2 py-1 bg-green-100 text-green-700 text-[10px] font-bold rounded flex items-center"><div className="w-1.5 h-1.5 bg-green-500 rounded-full mr-1"></div>AVAILABLE</span>
                              </div>
                              <div className="flex items-center justify-between p-3 border border-slate-100 rounded-xl bg-slate-50/50 hover:bg-slate-50 transition-colors">
                                <div className="flex items-center">
                                  <div className="w-8 h-8 rounded-full bg-white border border-slate-200 flex items-center justify-center font-bold text-slate-600 text-xs mr-3">SM</div>
                                  <div><p className="text-sm font-bold text-slate-800">Dr. Sarah Miller</p><p className="text-xs text-slate-500">Neurologist</p></div>
                                </div>
                                <span className="px-2 py-1 bg-amber-100 text-amber-700 text-[10px] font-bold rounded flex items-center"><div className="w-1.5 h-1.5 bg-amber-500 rounded-full mr-1"></div>IN SURGERY</span>
                              </div>
                            </div>
                          </div>
                        </div>
                      </div>
                    } />
                    
                    <Route path="/book" element={<BookingEngine />} />

                    <Route path="*" element={
                      <div className="bg-white p-10 rounded-2xl shadow-sm border border-slate-200 flex flex-col items-center justify-center text-center h-[500px] relative z-10 overflow-hidden">
                        <div className="absolute top-0 w-full h-1.5 bg-slate-200"></div>
                        <div className="w-20 h-20 bg-slate-50 rounded-full flex items-center justify-center mb-6 border border-slate-100 shadow-inner">
                          <Lock className="w-8 h-8 text-slate-400" />
                        </div>
                        <h2 className="text-2xl font-bold text-slate-800 mb-3">Enterprise Access Restricted</h2>
                        <p className="text-slate-500 max-w-md mb-6 leading-relaxed text-sm">
                          Your current IAM role <strong className="text-slate-700 bg-slate-100 px-2 py-0.5 rounded">System Admin</strong> does not have the required clearance to view this module, or your Enterprise License tier does not include this feature.
                        </p>
                        <button onClick={() => toast.error('Contacting super-admin is disabled in demo mode.')} className="px-6 py-2.5 bg-white border border-slate-200 text-slate-600 text-sm font-bold rounded-xl hover:bg-slate-50 transition-colors shadow-sm">
                          Request Module Access
                        </button>
                      </div>
                    } />
                  </Routes>
                </div>

                <footer className="mt-auto pt-8 border-t border-slate-200/60 flex flex-col md:flex-row justify-between items-center text-xs text-slate-400 pb-4 relative z-10 transform-gpu antialiased backface-hidden">
                  <p className="flex items-center"><Shield className="w-3 h-3 mr-1" /> © 2026 SmartClinic AI Technologies. All rights reserved.</p>
                  <div className="flex space-x-6 mt-4 md:mt-0 font-medium">
                    <span onClick={() => handleFeatureClick('HIPAA')} className="hover:text-brand-600 cursor-pointer transition-colors">HIPAA Compliance</span>
                    <span onClick={() => handleFeatureClick('Privacy')} className="hover:text-brand-600 cursor-pointer transition-colors">Privacy Policy</span>
                    <span onClick={() => handleFeatureClick('Terms')} className="hover:text-brand-600 cursor-pointer transition-colors">Terms of Service</span>
                    <span onClick={() => handleFeatureClick('API Docs')} className="hover:text-brand-600 cursor-pointer transition-colors">API Documentation</span>
                  </div>
                </footer>

              </div>
            </div>
          </main>
        </div>
      </>
    </Router>
  );
}

export default App;